package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContactPhone
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Engineering
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.HolidayVillage
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocalPolice
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppLanguage
import com.example.data.IndiaDirectoryCatalog
import com.example.data.IndiaStateInfo
import com.example.data.IndiaSubTab
import com.example.data.StateContactsCatalog
import com.example.ui.components.EmptyStateView
import com.example.ui.strings.AppStrings

@Composable
fun IndiaStatesScreen(
    language: AppLanguage,
    strings: AppStrings,
    onDialNumber: (String) -> Unit,
    onEmailDept: (String, String) -> Unit,
    onCopyText: (String) -> Unit,
    onOpenUrlInApp: (titleTe: String, titleEn: String, url: String, domain: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubTab by rememberSaveable { mutableStateOf(IndiaSubTab.STATES) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedStateId by rememberSaveable { mutableStateOf<String?>(null) }

    val selectedState = remember(selectedStateId) {
        selectedStateId?.let { id -> IndiaDirectoryCatalog.statesAndUts.firstOrNull { it.id == id } }
    }

    if (selectedState != null) {
        StateDetailScreen(
            state = selectedState,
            language = language,
            strings = strings,
            onBack = { selectedStateId = null },
            onDialNumber = onDialNumber,
            onEmailDept = onEmailDept,
            onCopyText = onCopyText,
            onOpenUrlInApp = onOpenUrlInApp,
            modifier = modifier
        )
        return
    }

    val filteredStates = remember(searchQuery) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) {
            IndiaDirectoryCatalog.statesAndUts
        } else {
            IndiaDirectoryCatalog.statesAndUts.filter { state ->
                val contacts = StateContactsCatalog.contactsFor(state.id)
                state.nameEn.lowercase().contains(q) ||
                    state.nameTe.lowercase().contains(q) ||
                    state.policeDomain.lowercase().contains(q) ||
                    state.statePortalDomain.lowercase().contains(q) ||
                    (state.helpline?.contains(q) == true) ||
                    contacts.any { c ->
                        c.email?.lowercase()?.contains(q) == true ||
                            c.phones.any { it.contains(q) } ||
                            c.departmentEn.lowercase().contains(q)
                    }
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .testTag("india_states_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "india_header") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = strings.indiaTitle,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = strings.indiaSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "india_subtab_row") {
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("india_subtab_row")
                ) {
                    SegmentedButton(
                        selected = selectedSubTab == IndiaSubTab.STATES,
                        onClick = { selectedSubTab = IndiaSubTab.STATES },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 3),
                        modifier = Modifier.testTag("subtab_india_states")
                    ) {
                        Text(strings.indiaStatesTabLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    SegmentedButton(
                        selected = selectedSubTab == IndiaSubTab.CONTACTS,
                        onClick = { selectedSubTab = IndiaSubTab.CONTACTS },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 3),
                        modifier = Modifier.testTag("subtab_india_contacts")
                    ) {
                        Text(strings.indiaContactsTabLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    SegmentedButton(
                        selected = selectedSubTab == IndiaSubTab.POLICE,
                        onClick = { selectedSubTab = IndiaSubTab.POLICE },
                        shape = SegmentedButtonDefaults.itemShape(index = 2, count = 3),
                        modifier = Modifier.testTag("subtab_india_police")
                    ) {
                        Text(strings.indiaPoliceTabLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }

            item(key = "india_search_bar") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = strings.searchStatePlaceholder,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = stringResource(R.string.cd_search_portals),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { searchQuery = "" },
                                modifier = Modifier.testTag("clear_india_search")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = stringResource(R.string.cd_clear_search)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("india_search_input")
                )
            }

            if (searchQuery.isBlank() && selectedSubTab != IndiaSubTab.CONTACTS) {
                item(key = "india_master_card") {
                    if (selectedSubTab == IndiaSubTab.STATES) {
                        MasterBannerCard(
                            icon = Icons.Outlined.Public,
                            title = strings.igodCardTitle,
                            subtitle = strings.igodCardSubtitle,
                            domain = "igod.gov.in",
                            onClick = {
                                onOpenUrlInApp(
                                    "IGOD భారత ప్రభుత్వ డైరెక్టరీ",
                                    "IGOD India Govt Directory",
                                    IndiaDirectoryCatalog.IGOD_URL,
                                    "igod.gov.in"
                                )
                            }
                        )
                    } else {
                        MasterBannerCard(
                            icon = Icons.Outlined.LocalPolice,
                            title = strings.digitalPoliceCardTitle,
                            subtitle = strings.digitalPoliceCardSubtitle,
                            domain = "digitalpolice.gov.in",
                            onClick = {
                                onOpenUrlInApp(
                                    "డిజిటల్ పోలీస్ (CCTNS)",
                                    "Digital Police Portal (CCTNS)",
                                    IndiaDirectoryCatalog.DIGITAL_POLICE_URL,
                                    "digitalpolice.gov.in"
                                )
                            }
                        )
                    }
                }
            }

            if (filteredStates.isEmpty()) {
                item(key = "india_empty") {
                    EmptyStateView(
                        icon = Icons.Outlined.SearchOff,
                        title = strings.noResultsTitle,
                        subtitle = strings.noResultsSubtitle,
                        actionLabel = strings.clearFilter,
                        onAction = { searchQuery = "" }
                    )
                }
            } else {
                when (selectedSubTab) {
                    IndiaSubTab.STATES -> {
                        items(
                            items = filteredStates,
                            key = { "st_${it.id}" },
                            contentType = { "state_card" }
                        ) { state ->
                            StateDepartmentsCard(
                                state = state,
                                language = language,
                                strings = strings,
                                onOpenStateDetail = { selectedStateId = state.id },
                                onOpenUrlInApp = onOpenUrlInApp
                            )
                        }
                    }

                    IndiaSubTab.CONTACTS -> {
                        items(
                            items = filteredStates,
                            key = { "ct_${it.id}" },
                            contentType = { "state_contacts_group" }
                        ) { state ->
                            StateContactsSummaryCard(
                                state = state,
                                language = language,
                                strings = strings,
                                onOpenStateDetail = { selectedStateId = state.id },
                                onDialNumber = onDialNumber,
                                onEmailDept = onEmailDept,
                                onCopyText = onCopyText,
                                onOpenUrlInApp = onOpenUrlInApp
                            )
                        }
                    }

                    IndiaSubTab.POLICE -> {
                        items(
                            items = filteredStates,
                            key = { "pl_${it.id}" },
                            contentType = { "police_card" }
                        ) { state ->
                            StatePoliceCard(
                                state = state,
                                language = language,
                                strings = strings,
                                onOpenPolice = {
                                    onOpenUrlInApp(
                                        "${state.nameTe} పోలీస్",
                                        "${state.nameEn} Police",
                                        state.policeUrl,
                                        state.policeDomain
                                    )
                                },
                                onOpenStateDetail = { selectedStateId = state.id }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MasterBannerCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    domain: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("india_master_banner_card")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = domain,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Icon(
                imageVector = Icons.Outlined.OpenInNew,
                contentDescription = stringResource(R.string.cd_open_portal),
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun StateDepartmentsCard(
    state: IndiaStateInfo,
    language: AppLanguage,
    strings: AppStrings,
    onOpenStateDetail: () -> Unit,
    onOpenUrlInApp: (titleTe: String, titleEn: String, url: String, domain: String) -> Unit
) {
    val contactCount = remember(state.id) { StateContactsCatalog.contactsFor(state.id).size }

    Card(
        onClick = onOpenStateDetail,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("state_card_${state.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StateHeaderRow(state = state, language = language, strings = strings)

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                AssistChip(
                    onClick = {
                        onOpenUrlInApp(
                            "${state.nameTe} ప్రభుత్వ పోర్టల్",
                            "${state.nameEn} State Portal",
                            state.statePortalUrl,
                            state.statePortalDomain
                        )
                    },
                    label = { Text(strings.deptStatePortal) },
                    leadingIcon = { Icon(Icons.Outlined.AccountBalance, null, Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("state_portal_${state.id}")
                )

                if (state.grievanceUrl != null && state.grievanceDomain != null) {
                    AssistChip(
                        onClick = {
                            onOpenUrlInApp(
                                "${state.nameTe} ఫిర్యాదులు",
                                "${state.nameEn} Grievance",
                                state.grievanceUrl,
                                state.grievanceDomain
                            )
                        },
                        label = { Text(strings.deptGrievance) },
                        leadingIcon = { Icon(Icons.Outlined.Feedback, null, Modifier.size(16.dp)) }
                    )
                }

                AssistChip(
                    onClick = {
                        onOpenUrlInApp(
                            "${state.nameTe} పోలీస్",
                            "${state.nameEn} Police",
                            state.policeUrl,
                            state.policeDomain
                        )
                    },
                    label = { Text(strings.deptPolice) },
                    leadingIcon = { Icon(Icons.Outlined.LocalPolice, null, Modifier.size(16.dp)) },
                    colors = AssistChipDefaults.assistChipColors(
                        leadingIconContentColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier.testTag("state_police_${state.id}")
                )

                if (state.registrationUrl != null && state.registrationDomain != null) {
                    AssistChip(
                        onClick = {
                            onOpenUrlInApp(
                                "${state.nameTe} రిజిస్ట్రేషన్",
                                "${state.nameEn} Registration",
                                state.registrationUrl,
                                state.registrationDomain
                            )
                        },
                        label = { Text(strings.deptLandReg) },
                        leadingIcon = { Icon(Icons.Outlined.Landscape, null, Modifier.size(16.dp)) }
                    )
                }

                AssistChip(
                    onClick = {
                        onOpenUrlInApp(
                            "పరివాహన్ (${state.nameTe})",
                            "Parivahan (${state.nameEn})",
                            IndiaDirectoryCatalog.PARIVAHAN_URL,
                            "parivahan.gov.in"
                        )
                    },
                    label = { Text(strings.deptTransport) },
                    leadingIcon = { Icon(Icons.Outlined.DirectionsCar, null, Modifier.size(16.dp)) }
                )

                AssistChip(
                    onClick = {
                        onOpenUrlInApp(
                            "eGramSwaraj (${state.nameTe})",
                            "eGramSwaraj (${state.nameEn})",
                            IndiaDirectoryCatalog.EGRAMSWARAJ_URL,
                            "egramswaraj.gov.in"
                        )
                    },
                    label = { Text(strings.deptPanchayat) },
                    leadingIcon = { Icon(Icons.Outlined.HolidayVillage, null, Modifier.size(16.dp)) }
                )

                AssistChip(
                    onClick = {
                        onOpenUrlInApp(
                            "NREGA (${state.nameTe})",
                            "MGNREGA (${state.nameEn})",
                            IndiaDirectoryCatalog.NREGA_INDIA_URL,
                            "nrega.nic.in"
                        )
                    },
                    label = { Text(strings.deptNrega) },
                    leadingIcon = { Icon(Icons.Outlined.Engineering, null, Modifier.size(16.dp)) }
                )
            }

            OutlinedButton(
                onClick = onOpenStateDetail,
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("state_contacts_btn_${state.id}")
            ) {
                Icon(Icons.Outlined.ContactPhone, null, Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${strings.viewContactsButton} ($contactCount)",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun StateContactsSummaryCard(
    state: IndiaStateInfo,
    language: AppLanguage,
    strings: AppStrings,
    onOpenStateDetail: () -> Unit,
    onDialNumber: (String) -> Unit,
    onEmailDept: (String, String) -> Unit,
    onCopyText: (String) -> Unit,
    onOpenUrlInApp: (titleTe: String, titleEn: String, url: String, domain: String) -> Unit
) {
    val contacts = remember(state.id) { StateContactsCatalog.contactsFor(state.id) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            onClick = onOpenStateDetail,
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("state_contacts_header_${state.id}")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.localizedName(language),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!state.helpline.isNullOrBlank()) {
                        Text(
                            text = "Helpline: ${state.helpline}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Text(
                    text = "${strings.openShort} →",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        contacts.forEach { contact ->
            StateDeptContactCard(
                stateName = state.localizedName(language),
                contact = contact,
                language = language,
                strings = strings,
                onDialNumber = onDialNumber,
                onEmailDept = onEmailDept,
                onCopyText = onCopyText,
                onOpenPortal = { url, domain ->
                    onOpenUrlInApp(
                        "${state.nameTe} - ${contact.departmentTe}",
                        "${state.nameEn} - ${contact.departmentEn}",
                        url,
                        domain
                    )
                }
            )
        }
    }
}

@Composable
private fun StateHeaderRow(
    state: IndiaStateInfo,
    language: AppLanguage,
    strings: AppStrings
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = state.localizedName(language),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = buildString {
                    append(if (language == AppLanguage.TELUGU) state.nameEn else state.nameTe)
                    if (!state.helpline.isNullOrBlank()) {
                        append(" • Helpline ${state.helpline}")
                    }
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Surface(
            shape = RoundedCornerShape(50.dp),
            color = if (state.isUnionTerritory) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.primaryContainer
            }
        ) {
            Text(
                text = if (state.isUnionTerritory) strings.utBadge else strings.stateBadge,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (state.isUnionTerritory) {
                    MaterialTheme.colorScheme.onSecondaryContainer
                } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                },
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
            )
        }
    }
}

@Composable
private fun StatePoliceCard(
    state: IndiaStateInfo,
    language: AppLanguage,
    strings: AppStrings,
    onOpenPolice: () -> Unit,
    onOpenStateDetail: () -> Unit
) {
    Card(
        onClick = onOpenStateDetail,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("police_card_${state.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocalPolice,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${state.localizedName(language)} ${strings.deptPolice}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = state.policeDomain,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onOpenPolice,
                shape = RoundedCornerShape(50.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.testTag("open_police_${state.id}")
            ) {
                Icon(
                    imageVector = Icons.Outlined.OpenInNew,
                    contentDescription = stringResource(R.string.cd_open_portal),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(strings.openShort, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
