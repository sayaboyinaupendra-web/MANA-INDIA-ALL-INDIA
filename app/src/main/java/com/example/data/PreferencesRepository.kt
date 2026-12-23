package com.example.data

import android.content.Context
import android.net.Uri
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

private val Context.manaApDataStore: DataStore<Preferences> by preferencesDataStore(name = "mana_ap_hub_prefs")

data class UserPreferencesData(
    val language: AppLanguage = AppLanguage.TELUGU,
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val openInAppBrowser: Boolean = true,
    val bookmarkedIds: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList(),
    val customPortals: List<GovernmentPortal> = emptyList()
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME = stringPreferencesKey("theme_preference")
        val IN_APP_BROWSER = booleanPreferencesKey("open_in_app_browser")
        val BOOKMARKS_JSON = stringPreferencesKey("bookmarked_ids_json")
        val RECENTS_JSON = stringPreferencesKey("recent_ids_json")
        val CUSTOM_PORTALS_JSON = stringPreferencesKey("custom_portals_json")
    }

    val preferencesFlow: Flow<UserPreferencesData> = context.manaApDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            UserPreferencesData(
                language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
                themePreference = ThemePreference.fromName(prefs[Keys.THEME]),
                openInAppBrowser = prefs[Keys.IN_APP_BROWSER] ?: true,
                bookmarkedIds = decodeStringSet(prefs[Keys.BOOKMARKS_JSON]),
                recentIds = decodeStringList(prefs[Keys.RECENTS_JSON]),
                customPortals = decodeCustomPortals(prefs[Keys.CUSTOM_PORTALS_JSON])
            )
        }

    suspend fun setLanguage(language: AppLanguage) {
        context.manaApDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setThemePreference(theme: ThemePreference) {
        context.manaApDataStore.edit { it[Keys.THEME] = theme.name }
    }

    suspend fun setOpenInAppBrowser(enabled: Boolean) {
        context.manaApDataStore.edit { it[Keys.IN_APP_BROWSER] = enabled }
    }

    suspend fun toggleBookmark(portalId: String) {
        context.manaApDataStore.edit { prefs ->
            val current = decodeStringSet(prefs[Keys.BOOKMARKS_JSON]).toMutableSet()
            if (!current.add(portalId)) {
                current.remove(portalId)
            }
            prefs[Keys.BOOKMARKS_JSON] = encodeStringList(current.toList())
        }
    }

    suspend fun toggleExternalPortalBookmark(portal: GovernmentPortal): Boolean {
        var added = false
        context.manaApDataStore.edit { prefs ->
            val bookmarks = decodeStringSet(prefs[Keys.BOOKMARKS_JSON]).toMutableSet()
            val customs = decodeCustomPortals(prefs[Keys.CUSTOM_PORTALS_JSON]).toMutableList()
            if (portal.id in bookmarks) {
                bookmarks.remove(portal.id)
                customs.removeAll { it.id == portal.id }
                added = false
            } else {
                bookmarks.add(portal.id)
                if (customs.none { it.id == portal.id }) {
                    customs.add(
                        0,
                        portal.copy(
                            category = PortalCategory.CUSTOM,
                            isCustom = true
                        )
                    )
                }
                added = true
            }
            prefs[Keys.BOOKMARKS_JSON] = encodeStringList(bookmarks.toList())
            prefs[Keys.CUSTOM_PORTALS_JSON] = encodeCustomPortals(customs)
        }
        return added
    }

    suspend fun recordRecent(portalId: String) {
        context.manaApDataStore.edit { prefs ->
            val current = decodeStringList(prefs[Keys.RECENTS_JSON]).toMutableList()
            current.remove(portalId)
            current.add(0, portalId)
            prefs[Keys.RECENTS_JSON] = encodeStringList(current.take(8))
        }
    }

    suspend fun clearRecents() {
        context.manaApDataStore.edit { it[Keys.RECENTS_JSON] = "[]" }
    }

    suspend fun addCustomPortal(title: String, rawUrl: String, note: String) {
        val normalizedUrl = normalizeUrl(rawUrl)
        val domain = extractDomain(normalizedUrl)
        val newPortal = GovernmentPortal(
            id = "custom_${System.currentTimeMillis()}",
            titleTe = title.trim(),
            titleEn = title.trim(),
            descriptionTe = note.trim().ifEmpty { domain },
            descriptionEn = note.trim().ifEmpty { domain },
            url = normalizedUrl,
            domain = domain,
            category = PortalCategory.CUSTOM,
            isCustom = true
        )
        context.manaApDataStore.edit { prefs ->
            val list = decodeCustomPortals(prefs[Keys.CUSTOM_PORTALS_JSON]).toMutableList()
            list.add(0, newPortal)
            prefs[Keys.CUSTOM_PORTALS_JSON] = encodeCustomPortals(list)

            val bookmarks = decodeStringSet(prefs[Keys.BOOKMARKS_JSON]).toMutableSet()
            bookmarks.add(newPortal.id)
            prefs[Keys.BOOKMARKS_JSON] = encodeStringList(bookmarks.toList())
        }
    }

    suspend fun deleteCustomPortal(portalId: String) {
        context.manaApDataStore.edit { prefs ->
            val list = decodeCustomPortals(prefs[Keys.CUSTOM_PORTALS_JSON])
                .filterNot { it.id == portalId }
            prefs[Keys.CUSTOM_PORTALS_JSON] = encodeCustomPortals(list)

            val bookmarks = decodeStringSet(prefs[Keys.BOOKMARKS_JSON]) - portalId
            prefs[Keys.BOOKMARKS_JSON] = encodeStringList(bookmarks.toList())

            val recents = decodeStringList(prefs[Keys.RECENTS_JSON]).filterNot { it == portalId }
            prefs[Keys.RECENTS_JSON] = encodeStringList(recents)
        }
    }

    companion object {
        fun normalizeUrl(rawUrl: String): String {
            val trimmed = rawUrl.trim()
            return if (trimmed.startsWith("http://", ignoreCase = true) ||
                trimmed.startsWith("https://", ignoreCase = true)
            ) {
                trimmed
            } else {
                "https://$trimmed"
            }
        }

        fun extractDomain(url: String): String {
            return try {
                val host = Uri.parse(url).host ?: return url
                host.removePrefix("www.")
            } catch (_: Exception) {
                url
            }
        }

        fun isValidUrl(rawUrl: String): Boolean {
            val trimmed = rawUrl.trim()
            if (trimmed.isBlank() || trimmed.contains(" ")) return false
            val normalized = normalizeUrl(trimmed)
            return try {
                val uri = Uri.parse(normalized)
                val scheme = uri.scheme?.lowercase()
                val host = uri.host
                (scheme == "https" || scheme == "http") &&
                    !host.isNullOrBlank() &&
                    host.contains(".")
            } catch (_: Exception) {
                false
            }
        }

        private fun encodeStringList(list: List<String>): String {
            val array = JSONArray()
            list.forEach { array.put(it) }
            return array.toString()
        }

        private fun decodeStringList(json: String?): List<String> {
            if (json.isNullOrBlank()) return emptyList()
            return try {
                val array = JSONArray(json)
                buildList {
                    for (i in 0 until array.length()) {
                        val value = array.optString(i)
                        if (value.isNotBlank()) add(value)
                    }
                }
            } catch (_: Exception) {
                emptyList()
            }
        }

        private fun decodeStringSet(json: String?): Set<String> =
            decodeStringList(json).toSet()

        private fun encodeCustomPortals(list: List<GovernmentPortal>): String {
            val array = JSONArray()
            list.forEach { portal ->
                val obj = JSONObject()
                obj.put("id", portal.id)
                obj.put("title", portal.titleEn)
                obj.put("url", portal.url)
                obj.put("note", portal.descriptionEn)
                array.put(obj)
            }
            return array.toString()
        }

        private fun decodeCustomPortals(json: String?): List<GovernmentPortal> {
            if (json.isNullOrBlank()) return emptyList()
            return try {
                val array = JSONArray(json)
                buildList {
                    for (i in 0 until array.length()) {
                        val obj = array.optJSONObject(i) ?: continue
                        val id = obj.optString("id")
                        val title = obj.optString("title")
                        val url = obj.optString("url")
                        val note = obj.optString("note")
                        if (id.isBlank() || title.isBlank() || url.isBlank()) continue
                        val domain = extractDomain(url)
                        add(
                            GovernmentPortal(
                                id = id,
                                titleTe = title,
                                titleEn = title,
                                descriptionTe = note.ifBlank { domain },
                                descriptionEn = note.ifBlank { domain },
                                url = url,
                                domain = domain,
                                category = PortalCategory.CUSTOM,
                                isCustom = true
                            )
                        )
                    }
                }
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
}
