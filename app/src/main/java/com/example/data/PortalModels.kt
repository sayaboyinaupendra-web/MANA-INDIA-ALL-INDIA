package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.CategoryAgriTint
import com.example.ui.theme.CategoryCivicTint
import com.example.ui.theme.CategoryEducationTint
import com.example.ui.theme.CategoryHealthTint
import com.example.ui.theme.CategoryLandTint
import com.example.ui.theme.CategoryPowerTint
import com.example.ui.theme.CategoryTransportTint
import com.example.ui.theme.CategoryWelfareTint

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val englishLabel: String,
    val shortBadge: String
) {
    TELUGU("te", "తెలుగు", "Telugu", "తె"),
    ENGLISH("en", "English", "English", "EN"),
    HINDI("hi", "हिन्दी", "Hindi", "हि"),
    TAMIL("ta", "தமிழ்", "Tamil", "த"),
    KANNADA("kn", "ಕನ್ನಡ", "Kannada", "ಕ"),
    MALAYALAM("ml", "മലയാളം", "Malayalam", "മ"),
    MARATHI("mr", "मराठी", "Marathi", "म"),
    BENGALI("bn", "বাংলা", "Bengali", "বা"),
    GUJARATI("gu", "ગુજરાતી", "Gujarati", "ગુ"),
    ODIA("or", "ଓଡ଼ିଆ", "Odia", "ଓ"),
    PUNJABI("pa", "ਪੰਜਾਬੀ", "Punjabi", "ਪੰ"),
    URDU("ur", "اردو", "Urdu", "اردو"),
    ASSAMESE("as", "অসমীয়া", "Assamese", "অ");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: TELUGU
    }
}

enum class ThemePreference {
    SYSTEM, LIGHT, DARK;

    companion object {
        fun fromName(value: String?): ThemePreference =
            entries.firstOrNull { it.name == value } ?: SYSTEM
    }
}

enum class MainTab {
    HOME, INDIA, SAVED, HELPLINES, SETTINGS
}

enum class ContactsSubTab {
    HELPLINES, OFFICERS
}

enum class IndiaSubTab {
    STATES, CONTACTS, POLICE
}

enum class PortalCategory(
    val id: String,
    val titleTe: String,
    val titleEn: String,
    val accentColor: Color
) {
    ALL("all", "అన్నీ", "All", CategoryCivicTint),
    CIVIC("civic", "పౌర సేవలు", "Civic Services", CategoryCivicTint),
    MUNICIPAL("municipal", "మున్సిపల్", "Municipal", Color(0xFF1E6A75)),
    PANCHAYAT("panchayat", "పంచాయితీ", "Panchayat Raj", Color(0xFF3E7043)),
    MGNREGA("mgnrega", "కరువు పని (NREGA)", "Drought Work", Color(0xFF9E5A1E)),
    TRANSPORT("transport", "రోడ్డు రవాణా", "Road Transport", CategoryTransportTint),
    TEMPLES("temples", "ఆలయాలు & TTD", "Temples & TTD", Color(0xFFB3541E)),
    LAND("land", "భూమి & రిజిస్ట్రేషన్", "Land & Property", CategoryLandTint),
    HEALTH_SAFETY("health", "ఆరోగ్యం & బ్లడ్", "Health & Blood", CategoryHealthTint),
    WELFARE("welfare", "సంక్షేమం & రేషన్", "Welfare & Ration", CategoryWelfareTint),
    POWER("power", "విద్యుత్ బిల్లులు", "Electricity", CategoryPowerTint),
    EDUCATION("education", "విద్య & ఉద్యోగాలు", "Education & Jobs", CategoryEducationTint),
    AGRICULTURE("agriculture", "వ్యవసాయం", "Agriculture", CategoryAgriTint),
    CUSTOM("custom", "నా లింకులు", "My Links", CategoryCivicTint);

    fun localizedTitle(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) titleTe else titleEn
}

data class GovernmentPortal(
    val id: String,
    val titleTe: String,
    val titleEn: String,
    val descriptionTe: String,
    val descriptionEn: String,
    val url: String,
    val domain: String,
    val category: PortalCategory,
    val keywords: List<String> = emptyList(),
    val isPopular: Boolean = false,
    val isCustom: Boolean = false
) {
    fun localizedTitle(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) titleTe else titleEn

    fun secondaryTitle(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) titleEn else titleTe

    fun localizedDescription(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) descriptionTe else descriptionEn
}

data class HelplineItem(
    val id: String,
    val number: String,
    val titleTe: String,
    val titleEn: String,
    val subtitleTe: String,
    val subtitleEn: String,
    val categoryTagTe: String,
    val categoryTagEn: String,
    val isEmergency: Boolean = false
) {
    fun localizedTitle(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) titleTe else titleEn

    fun localizedSubtitle(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) subtitleTe else subtitleEn

    fun localizedTag(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) categoryTagTe else categoryTagEn
}

data class OfficerContact(
    val id: String,
    val districtTe: String,
    val districtEn: String,
    val roleTe: String,
    val roleEn: String,
    val email: String,
    val phoneNumbers: List<String>,
    val portalUrl: String,
    val portalDomain: String
) {
    fun localizedDistrict(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) districtTe else districtEn

    fun localizedRole(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) roleTe else roleEn
}

data class StateDeptContact(
    val departmentTe: String,
    val departmentEn: String,
    val email: String? = null,
    val phones: List<String> = emptyList(),
    val portalUrl: String? = null,
    val portalDomain: String? = null
) {
    fun localizedDepartment(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) departmentTe else departmentEn
}

data class IndiaStateInfo(
    val id: String,
    val nameTe: String,
    val nameEn: String,
    val isUnionTerritory: Boolean,
    val statePortalUrl: String,
    val statePortalDomain: String,
    val policeUrl: String,
    val policeDomain: String,
    val registrationUrl: String? = null,
    val registrationDomain: String? = null,
    val grievanceUrl: String? = null,
    val grievanceDomain: String? = null,
    val helpline: String? = null
) {
    fun localizedName(language: AppLanguage): String =
        if (language == AppLanguage.TELUGU) nameTe else nameEn
}
