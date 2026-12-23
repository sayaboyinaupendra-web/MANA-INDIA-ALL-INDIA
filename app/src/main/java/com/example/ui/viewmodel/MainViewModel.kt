package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ApPortalCatalog
import com.example.data.AppLanguage
import com.example.data.GovernmentPortal
import com.example.data.MainTab
import com.example.data.PortalCategory
import com.example.data.PreferencesRepository
import com.example.data.ThemePreference
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val language: AppLanguage = AppLanguage.TELUGU,
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val openInAppBrowser: Boolean = true,
    val currentTab: MainTab = MainTab.HOME,
    val searchQuery: String = "",
    val selectedCategory: PortalCategory = PortalCategory.ALL,
    val allPortals: List<GovernmentPortal> = ApPortalCatalog.portals,
    val filteredPortals: List<GovernmentPortal> = ApPortalCatalog.portals,
    val popularPortals: List<GovernmentPortal> = ApPortalCatalog.portals.filter { it.isPopular },
    val recentPortals: List<GovernmentPortal> = emptyList(),
    val bookmarkedPortals: List<GovernmentPortal> = emptyList(),
    val customPortals: List<GovernmentPortal> = emptyList(),
    val bookmarkedIds: Set<String> = emptySet(),
    val activeBrowserPortal: GovernmentPortal? = null,
    val showAddLinkDialog: Boolean = false,
    val portalPendingDelete: GovernmentPortal? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PreferencesRepository(application.applicationContext)

    private val currentTabFlow = MutableStateFlow(MainTab.HOME)
    private val searchQueryFlow = MutableStateFlow("")
    private val selectedCategoryFlow = MutableStateFlow(PortalCategory.ALL)
    private val activeBrowserPortalFlow = MutableStateFlow<GovernmentPortal?>(null)
    private val showAddLinkDialogFlow = MutableStateFlow(false)
    private val portalPendingDeleteFlow = MutableStateFlow<GovernmentPortal?>(null)

    private val _toastEvents = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val toastEvents: SharedFlow<String> = _toastEvents.asSharedFlow()

    val uiState: StateFlow<MainUiState> = combine(
        repository.preferencesFlow,
        currentTabFlow,
        searchQueryFlow,
        selectedCategoryFlow,
        combine(
            activeBrowserPortalFlow,
            showAddLinkDialogFlow,
            portalPendingDeleteFlow
        ) { browser, addDialog, pendingDelete -> Triple(browser, addDialog, pendingDelete) }
    ) { prefs, tab, query, category, overlay ->
        val mergedPortals = prefs.customPortals + ApPortalCatalog.portals
        val portalMap = mergedPortals.associateBy { it.id }

        val trimmed = query.trim().lowercase()
        val filtered = mergedPortals.filter { portal ->
            val matchesCategory = when (category) {
                PortalCategory.ALL -> true
                PortalCategory.CUSTOM -> portal.isCustom
                else -> portal.category == category
            }
            val matchesQuery = if (trimmed.isEmpty()) {
                true
            } else {
                portal.titleEn.lowercase().contains(trimmed) ||
                    portal.titleTe.lowercase().contains(trimmed) ||
                    portal.descriptionEn.lowercase().contains(trimmed) ||
                    portal.descriptionTe.lowercase().contains(trimmed) ||
                    portal.domain.lowercase().contains(trimmed) ||
                    portal.category.titleEn.lowercase().contains(trimmed) ||
                    portal.category.titleTe.lowercase().contains(trimmed) ||
                    portal.keywords.any { it.lowercase().contains(trimmed) }
            }
            matchesCategory && matchesQuery
        }

        MainUiState(
            language = prefs.language,
            themePreference = prefs.themePreference,
            openInAppBrowser = prefs.openInAppBrowser,
            currentTab = tab,
            searchQuery = query,
            selectedCategory = category,
            allPortals = mergedPortals,
            filteredPortals = filtered,
            popularPortals = ApPortalCatalog.portals.filter { it.isPopular },
            recentPortals = prefs.recentIds.mapNotNull { portalMap[it] },
            bookmarkedPortals = mergedPortals.filter { it.id in prefs.bookmarkedIds },
            customPortals = prefs.customPortals,
            bookmarkedIds = prefs.bookmarkedIds,
            activeBrowserPortal = overlay.first,
            showAddLinkDialog = overlay.second,
            portalPendingDelete = overlay.third
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MainUiState()
    )

    fun selectTab(tab: MainTab) {
        currentTabFlow.value = tab
    }

    fun updateSearchQuery(query: String) {
        searchQueryFlow.value = query
    }

    fun selectCategory(category: PortalCategory) {
        selectedCategoryFlow.value = category
    }

    fun clearFilters() {
        searchQueryFlow.value = ""
        selectedCategoryFlow.value = PortalCategory.ALL
    }

    fun toggleLanguage() {
        val next = if (uiState.value.language == AppLanguage.TELUGU) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.TELUGU
        }
        viewModelScope.launch { repository.setLanguage(next) }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { repository.setLanguage(language) }
    }

    fun setThemePreference(theme: ThemePreference) {
        viewModelScope.launch { repository.setThemePreference(theme) }
    }

    fun setOpenInAppBrowser(enabled: Boolean) {
        viewModelScope.launch { repository.setOpenInAppBrowser(enabled) }
    }

    fun toggleBookmark(portal: GovernmentPortal, addedMsg: String, removedMsg: String) {
        val isCatalogPortal = ApPortalCatalog.portals.any { it.id == portal.id }
        val isCurrentlySaved = portal.id in uiState.value.bookmarkedIds
        viewModelScope.launch {
            if (isCatalogPortal || portal.isCustom) {
                repository.toggleBookmark(portal.id)
                _toastEvents.emit(if (isCurrentlySaved) removedMsg else addedMsg)
            } else {
                val added = repository.toggleExternalPortalBookmark(portal)
                _toastEvents.emit(if (added) addedMsg else removedMsg)
            }
        }
    }

    fun openPortal(portal: GovernmentPortal, openExternal: (String) -> Unit) {
        viewModelScope.launch {
            repository.recordRecent(portal.id)
        }
        if (uiState.value.openInAppBrowser) {
            activeBrowserPortalFlow.value = portal
        } else {
            openExternal(portal.url)
        }
    }

    fun openPortalAlwaysInApp(portal: GovernmentPortal) {
        activeBrowserPortalFlow.value = portal
    }

    fun closeBrowser() {
        activeBrowserPortalFlow.value = null
    }

    fun clearRecents(doneMsg: String) {
        viewModelScope.launch {
            repository.clearRecents()
            _toastEvents.emit(doneMsg)
        }
    }

    fun openAddLinkDialog() {
        showAddLinkDialogFlow.value = true
    }

    fun dismissAddLinkDialog() {
        showAddLinkDialogFlow.value = false
    }

    fun addCustomPortal(title: String, rawUrl: String, note: String, addedMsg: String) {
        viewModelScope.launch {
            repository.addCustomPortal(title, rawUrl, note)
            showAddLinkDialogFlow.value = false
            _toastEvents.emit(addedMsg)
        }
    }

    fun requestDeleteCustomPortal(portal: GovernmentPortal) {
        portalPendingDeleteFlow.value = portal
    }

    fun dismissDeleteDialog() {
        portalPendingDeleteFlow.value = null
    }

    fun confirmDeleteCustomPortal(deletedMsg: String) {
        val target = portalPendingDeleteFlow.value ?: return
        viewModelScope.launch {
            repository.deleteCustomPortal(target.id)
            portalPendingDeleteFlow.value = null
            _toastEvents.emit(deletedMsg)
        }
    }
}
