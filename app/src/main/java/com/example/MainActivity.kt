package com.example

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.MainTab
import com.example.data.ThemePreference
import com.example.ui.components.AddCustomLinkDialog
import com.example.ui.components.LanguagePickerDialog
import com.example.ui.screens.HelplinesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IndiaStatesScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.WebBrowserScreen
import com.example.ui.strings.stringsFor
import com.example.ui.theme.ManaIndiaHubTheme
import com.example.ui.viewmodel.MainViewModel
import kotlinx.coroutines.launch

private data class NavDestination(
    val tab: MainTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = when (uiState.themePreference) {
                ThemePreference.SYSTEM -> isSystemInDarkTheme()
                ThemePreference.LIGHT -> false
                ThemePreference.DARK -> true
            }
            val strings = stringsFor(uiState.language)

            ManaIndiaHubTheme(
                darkTheme = darkTheme,
                language = uiState.language
            ) {
                ManaIndiaHubApp(
                    viewModel = viewModel,
                    uiState = uiState,
                    strings = strings
                )
            }
        }
    }
}

@Composable
private fun ManaIndiaHubApp(
    viewModel: MainViewModel,
    uiState: com.example.ui.viewmodel.MainUiState,
    strings: com.example.ui.strings.AppStrings
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showLanguageDialog by remember { mutableStateOf(false) }

    LaunchedEffect(viewModel) {
        viewModel.toastEvents.collect { msg ->
            snackbarHostState.showSnackbar(
                message = msg,
                duration = SnackbarDuration.Short
            )
        }
    }

    val openExternal: (String) -> Unit = { url ->
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (_: Exception) {
            scope.launch {
                snackbarHostState.showSnackbar(strings.browserErrorTitle)
            }
        }
    }

    val dialNumber: (String) -> Unit = { number ->
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
            context.startActivity(intent)
        } catch (_: Exception) {
            scope.launch {
                snackbarHostState.showSnackbar(number)
            }
        }
    }

    val copyUrl: (String) -> Unit = { url ->
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(strings.appTitle, url))
        scope.launch {
            snackbarHostState.showSnackbar(strings.linkCopied)
        }
    }

    val shareUrl: (String, String) -> Unit = { title, url ->
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, "$title\n$url")
        }
        context.startActivity(Intent.createChooser(sendIntent, title))
    }

    val emailOfficer: (String, String) -> Unit = { email, district ->
        try {
            val mailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$email")
                putExtra(Intent.EXTRA_SUBJECT, district)
            }
            context.startActivity(mailIntent)
        } catch (_: Exception) {
            copyUrl(email)
        }
    }

    // Back handler for secondary tabs returning to Home
    if (uiState.activeBrowserPortal == null && uiState.currentTab != MainTab.HOME) {
        BackHandler {
            viewModel.selectTab(MainTab.HOME)
        }
    }

    val navDestinations = remember(strings) {
        listOf(
            NavDestination(
                tab = MainTab.HOME,
                label = strings.navHome,
                selectedIcon = Icons.Rounded.Home,
                unselectedIcon = Icons.Outlined.Home,
                testTag = "nav_home"
            ),
            NavDestination(
                tab = MainTab.INDIA,
                label = strings.navIndia,
                selectedIcon = Icons.Rounded.Public,
                unselectedIcon = Icons.Outlined.Public,
                testTag = "nav_india"
            ),
            NavDestination(
                tab = MainTab.SAVED,
                label = strings.navSaved,
                selectedIcon = Icons.Rounded.Bookmark,
                unselectedIcon = Icons.Outlined.BookmarkBorder,
                testTag = "nav_saved"
            ),
            NavDestination(
                tab = MainTab.HELPLINES,
                label = strings.navHelplines,
                selectedIcon = Icons.Rounded.SupportAgent,
                unselectedIcon = Icons.Outlined.SupportAgent,
                testTag = "nav_helplines"
            ),
            NavDestination(
                tab = MainTab.SETTINGS,
                label = strings.navSettings,
                selectedIcon = Icons.Rounded.Settings,
                unselectedIcon = Icons.Outlined.Settings,
                testTag = "nav_settings"
            )
        )
    }

    val browserPortal = uiState.activeBrowserPortal
    if (browserPortal != null) {
        WebBrowserScreen(
            portal = browserPortal,
            language = uiState.language,
            isBookmarked = browserPortal.id in uiState.bookmarkedIds,
            strings = strings,
            onClose = viewModel::closeBrowser,
            onToggleBookmark = {
                viewModel.toggleBookmark(
                    portal = browserPortal,
                    addedMsg = strings.savedAdded,
                    removedMsg = strings.savedRemoved
                )
            },
            onCopyUrl = copyUrl,
            onShareUrl = shareUrl,
            onOpenExternal = openExternal
        )
    } else {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavigationRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (!useNavigationRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 3.dp
                        ) {
                            navDestinations.forEach { dest ->
                                val selected = uiState.currentTab == dest.tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label,
                                            maxLines = 1,
                                            softWrap = false,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavigationRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            navDestinations.forEach { dest ->
                                val selected = uiState.currentTab == dest.tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) },
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        when (uiState.currentTab) {
                            MainTab.HOME -> HomeScreen(
                                uiState = uiState,
                                strings = strings,
                                onSearchChange = viewModel::updateSearchQuery,
                                onCategorySelected = viewModel::selectCategory,
                                onClearFilters = viewModel::clearFilters,
                                onOpenLanguagePicker = { showLanguageDialog = true },
                                onOpenPortal = { portal ->
                                    viewModel.openPortal(portal, openExternal)
                                },
                                onToggleBookmark = { portal ->
                                    viewModel.toggleBookmark(
                                        portal = portal,
                                        addedMsg = strings.savedAdded,
                                        removedMsg = strings.savedRemoved
                                    )
                                },
                                onDeleteCustomPortal = viewModel::requestDeleteCustomPortal,
                                onAddCustomLink = viewModel::openAddLinkDialog,
                                onOpenDisclaimer = { viewModel.selectTab(MainTab.SETTINGS) }
                            )

                            MainTab.INDIA -> IndiaStatesScreen(
                                language = uiState.language,
                                strings = strings,
                                onDialNumber = dialNumber,
                                onEmailDept = emailOfficer,
                                onCopyText = copyUrl,
                                onOpenUrlInApp = { titleTe, titleEn, url, domain ->
                                    viewModel.openPortalAlwaysInApp(
                                        com.example.data.GovernmentPortal(
                                            id = "india_${domain.replace('.', '_')}",
                                            titleTe = titleTe,
                                            titleEn = titleEn,
                                            descriptionTe = domain,
                                            descriptionEn = domain,
                                            url = url,
                                            domain = domain,
                                            category = com.example.data.PortalCategory.CIVIC
                                        )
                                    )
                                }
                            )

                            MainTab.SAVED -> SavedScreen(
                                uiState = uiState,
                                strings = strings,
                                onOpenPortal = { portal ->
                                    viewModel.openPortal(portal, openExternal)
                                },
                                onToggleBookmark = { portal ->
                                    viewModel.toggleBookmark(
                                        portal = portal,
                                        addedMsg = strings.savedAdded,
                                        removedMsg = strings.savedRemoved
                                    )
                                },
                                onDeleteCustomPortal = viewModel::requestDeleteCustomPortal,
                                onAddCustomLink = viewModel::openAddLinkDialog
                            )

                            MainTab.HELPLINES -> HelplinesScreen(
                                language = uiState.language,
                                strings = strings,
                                onDialNumber = dialNumber,
                                onEmailOfficer = emailOfficer,
                                onCopyText = copyUrl,
                                onOpenDistrictPortal = { officer ->
                                    viewModel.openPortalAlwaysInApp(
                                        com.example.data.GovernmentPortal(
                                            id = officer.id,
                                            titleTe = "${officer.districtTe} పోర్టల్",
                                            titleEn = "${officer.districtEn} Portal",
                                            descriptionTe = officer.roleTe,
                                            descriptionEn = officer.roleEn,
                                            url = officer.portalUrl,
                                            domain = officer.portalDomain,
                                            category = com.example.data.PortalCategory.CIVIC
                                        )
                                    )
                                }
                            )

                            MainTab.SETTINGS -> SettingsScreen(
                                uiState = uiState,
                                strings = strings,
                                onOpenLanguagePicker = { showLanguageDialog = true },
                                onSelectTheme = viewModel::setThemePreference,
                                onToggleInAppBrowser = viewModel::setOpenInAppBrowser,
                                onClearHistory = { viewModel.clearRecents(strings.clearHistoryDone) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showLanguageDialog) {
        LanguagePickerDialog(
            selected = uiState.language,
            title = strings.chooseLanguageTitle,
            cancelLabel = strings.cancelAction,
            onSelect = { selectedLang ->
                viewModel.setLanguage(selectedLang)
                showLanguageDialog = false
            },
            onDismiss = { showLanguageDialog = false }
        )
    }

    if (uiState.showAddLinkDialog) {
        AddCustomLinkDialog(
            strings = strings,
            onDismiss = viewModel::dismissAddLinkDialog,
            onSave = { title, url, note ->
                viewModel.addCustomPortal(title, url, note, strings.customAdded)
            }
        )
    }

    val pendingDelete = uiState.portalPendingDelete
    if (pendingDelete != null) {
        AlertDialog(
            onDismissRequest = viewModel::dismissDeleteDialog,
            title = { Text(strings.confirmDeleteCustomTitle) },
            text = {
                Text("${pendingDelete.localizedTitle(uiState.language)}\n${strings.confirmDeleteCustomBody}")
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.confirmDeleteCustomPortal(strings.customDeleted) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.testTag("confirm_delete_custom_button")
                ) {
                    Text(strings.deleteAction)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = viewModel::dismissDeleteDialog,
                    modifier = Modifier.testTag("cancel_delete_custom_button")
                ) {
                    Text(strings.cancelAction)
                }
            }
        )
    }
}
