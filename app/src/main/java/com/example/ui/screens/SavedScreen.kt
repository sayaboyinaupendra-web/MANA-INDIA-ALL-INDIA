package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.GovernmentPortal
import com.example.ui.components.EmptyStateView
import com.example.ui.components.PortalCard
import com.example.ui.strings.AppStrings
import com.example.ui.viewmodel.MainUiState

@Composable
fun SavedScreen(
    uiState: MainUiState,
    strings: AppStrings,
    onOpenPortal: (GovernmentPortal) -> Unit,
    onToggleBookmark: (GovernmentPortal) -> Unit,
    onDeleteCustomPortal: (GovernmentPortal) -> Unit,
    onAddCustomLink: () -> Unit,
    modifier: Modifier = Modifier
) {
    val savedStandard = uiState.bookmarkedPortals.filterNot { it.isCustom }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .testTag("saved_portal_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "saved_header") {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = strings.navSaved,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = strings.resultsCountLabel(uiState.bookmarkedPortals.size),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.customPortals.isNotEmpty()) {
                item(key = "custom_section_header") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.customPortalsTitle,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                items(uiState.customPortals, key = { "saved_custom_${it.id}" }) { portal ->
                    PortalCard(
                        portal = portal,
                        language = uiState.language,
                        isBookmarked = portal.id in uiState.bookmarkedIds,
                        strings = strings,
                        onClick = { onOpenPortal(portal) },
                        onToggleBookmark = { onToggleBookmark(portal) },
                        onDeleteCustom = { onDeleteCustomPortal(portal) }
                    )
                }
            }

            if (savedStandard.isNotEmpty()) {
                item(key = "bookmarked_section_header") {
                    Text(
                        text = strings.allPortalsTitle,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
                items(savedStandard, key = { "saved_${it.id}" }) { portal ->
                    PortalCard(
                        portal = portal,
                        language = uiState.language,
                        isBookmarked = true,
                        strings = strings,
                        onClick = { onOpenPortal(portal) },
                        onToggleBookmark = { onToggleBookmark(portal) }
                    )
                }
            }

            if (uiState.bookmarkedPortals.isEmpty() && uiState.customPortals.isEmpty()) {
                item(key = "saved_empty") {
                    EmptyStateView(
                        icon = Icons.Outlined.BookmarkBorder,
                        title = strings.savedEmptyTitle,
                        subtitle = strings.savedEmptySubtitle,
                        actionLabel = strings.addLinkButton,
                        onAction = onAddCustomLink
                    )
                }
            }

            if (uiState.recentPortals.isNotEmpty()) {
                item(key = "recent_header") {
                    Text(
                        text = strings.recentlyOpenedTitle,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
                items(uiState.recentPortals.take(4), key = { "saved_recent_${it.id}" }) { portal ->
                    PortalCard(
                        portal = portal,
                        language = uiState.language,
                        isBookmarked = portal.id in uiState.bookmarkedIds,
                        strings = strings,
                        onClick = { onOpenPortal(portal) },
                        onToggleBookmark = { onToggleBookmark(portal) },
                        onDeleteCustom = if (portal.isCustom) {
                            { onDeleteCustomPortal(portal) }
                        } else null
                    )
                }
            }
        }

        ExtendedFloatingActionButton(
            onClick = onAddCustomLink,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null
                )
            },
            text = { Text(strings.addLinkButton) },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 20.dp, bottom = 20.dp)
                .testTag("saved_add_link_fab")
        )
    }
}
