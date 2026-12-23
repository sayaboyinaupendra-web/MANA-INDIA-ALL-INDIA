package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Engineering
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.HolidayVillage
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocalPolice
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import com.example.data.StateContactsCatalog
import com.example.data.StateDeptContact
import com.example.ui.strings.AppStrings

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StateDetailScreen(
    state: IndiaStateInfo,
    language: AppLanguage,
    strings: AppStrings,
    onBack: () -> Unit,
    onDialNumber: (String) -> Unit,
    onEmailDept: (String, String) -> Unit,
    onCopyText: (String) -> Unit,
    onOpenUrlInApp: (titleTe: String, titleEn: String, url: String, domain: String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val contacts = remember(state.id) { StateContactsCatalog.contactsFor(state.id) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .testTag("state_detail_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "detail_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("state_detail_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_browser_back)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = state.localizedName(language),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (language == AppLanguage.TELUGU) state.nameEn else state.nameTe,
                            style = MaterialTheme.typography.bodySmall,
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
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            item(key = "detail_note") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.stateContactsNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item(key = "contacts_heading") {
                Text(
                    text = strings.stateContactsSectionTitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(
                items = contacts,
                key = { "${state.id}_${it.departmentEn}" },
                contentType = { "state_contact" }
            ) { contact ->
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

            item(key = "portals_heading") {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.statePortalsSectionTitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item(key = "portals_chips_card") {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    FlowRow(
                        modifier = Modifier.padding(14.dp),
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
                            leadingIcon = {
                                Icon(Icons.Outlined.AccountBalance, null, Modifier.size(16.dp))
                            }
                        )
                        if (state.grievanceUrl != null && state.grievanceDomain != null) {
                            AssistChip(
                                onClick = {
                                    onOpenUrlInApp(
                                        "${state.nameTe} ఫిర్యాదుల పోర్టల్",
                                        "${state.nameEn} Grievance Portal",
                                        state.grievanceUrl,
                                        state.grievanceDomain
                                    )
                                },
                                label = { Text(strings.deptGrievance) },
                                leadingIcon = {
                                    Icon(Icons.Outlined.Feedback, null, Modifier.size(16.dp))
                                }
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
                            leadingIcon = {
                                Icon(Icons.Outlined.LocalPolice, null, Modifier.size(16.dp))
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                leadingIconContentColor = MaterialTheme.colorScheme.error
                            )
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
                                leadingIcon = {
                                    Icon(Icons.Outlined.Landscape, null, Modifier.size(16.dp))
                                }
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
                            leadingIcon = {
                                Icon(Icons.Outlined.DirectionsCar, null, Modifier.size(16.dp))
                            }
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
                            leadingIcon = {
                                Icon(Icons.Outlined.HolidayVillage, null, Modifier.size(16.dp))
                            }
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
                            leadingIcon = {
                                Icon(Icons.Outlined.Engineering, null, Modifier.size(16.dp))
                            }
                        )
                        AssistChip(
                            onClick = {
                                onOpenUrlInApp(
                                    "IGOD భారత డైరెక్టరీ",
                                    "IGOD India Govt Directory",
                                    IndiaDirectoryCatalog.IGOD_URL,
                                    "igod.gov.in"
                                )
                            },
                            label = { Text("IGOD") },
                            leadingIcon = {
                                Icon(Icons.Outlined.Public, null, Modifier.size(16.dp))
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StateDeptContactCard(
    stateName: String,
    contact: StateDeptContact,
    language: AppLanguage,
    strings: AppStrings,
    onDialNumber: (String) -> Unit,
    onEmailDept: (String, String) -> Unit,
    onCopyText: (String) -> Unit,
    onOpenPortal: (String, String) -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AccountBalance,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = contact.localizedDepartment(language),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stateName,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }

            if (!contact.email.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(start = 10.dp, end = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = contact.email,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onCopyText(contact.email) }) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = stringResource(R.string.cd_browser_copy),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            if (contact.phones.isNotEmpty()) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    contact.phones.forEach { phone ->
                        OutlinedButton(
                            onClick = { onDialNumber(phone) },
                            shape = RoundedCornerShape(50.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Call,
                                contentDescription = stringResource(R.string.cd_dial_helpline),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(phone, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                        }
                    }
                }
            }

            if (!contact.email.isNullOrBlank() || (contact.portalUrl != null && contact.portalDomain != null)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (!contact.email.isNullOrBlank()) {
                        Button(
                            onClick = {
                                onEmailDept(contact.email, "$stateName - ${contact.localizedDepartment(language)}")
                            },
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.Email, null, Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.emailButton, maxLines = 1)
                        }
                    }
                    if (contact.portalUrl != null && contact.portalDomain != null) {
                        OutlinedButton(
                            onClick = { onOpenPortal(contact.portalUrl, contact.portalDomain) },
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Outlined.OpenInNew, null, Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.openShort, maxLines = 1)
                        }
                    }
                }
            }
        }
    }
}
