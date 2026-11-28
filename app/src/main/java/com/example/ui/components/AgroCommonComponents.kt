package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.i18n.AgroStrings
import com.example.model.AppLanguage
import com.example.model.AvailabilityStatus
import com.example.model.EnquiryStatus
import com.example.model.ProductCategory
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroHarvestYellow
import com.example.ui.theme.AgroSoftGreenContainer
import com.example.ui.theme.AgroWarmYellowContainer
import com.example.ui.theme.CategoryFertilizersColor
import com.example.ui.theme.CategoryInsecticidesColor
import com.example.ui.theme.CategoryPesticidesColor
import com.example.ui.theme.CategorySeedsColor
import com.example.ui.theme.StatusCompletedBg
import com.example.ui.theme.StatusCompletedGreen
import com.example.ui.theme.StatusContactedBg
import com.example.ui.theme.StatusContactedTeal
import com.example.ui.theme.StatusPendingAmber
import com.example.ui.theme.StatusPendingBg
import com.example.util.WhatsappHelper

fun categoryIcon(category: ProductCategory): ImageVector = when (category) {
    ProductCategory.ALL -> Icons.Default.Eco
    ProductCategory.SEEDS -> Icons.Default.Eco
    ProductCategory.FERTILIZERS -> Icons.Default.Science
    ProductCategory.PESTICIDES -> Icons.Default.Shield
    ProductCategory.INSECTICIDES -> Icons.Default.BugReport
}

fun categoryAccentColor(category: ProductCategory): Color = when (category) {
    ProductCategory.ALL -> AgroDarkGreen
    ProductCategory.SEEDS -> CategorySeedsColor
    ProductCategory.FERTILIZERS -> CategoryFertilizersColor
    ProductCategory.PESTICIDES -> CategoryPesticidesColor
    ProductCategory.INSECTICIDES -> CategoryInsecticidesColor
}

@Composable
fun LanguageSelectorRow(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AppLanguage.entries.forEach { lang ->
            val isSelected = lang == selectedLanguage
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelectLanguage(lang) }
                    .testTag("language_pill_${lang.code}"),
                shape = RoundedCornerShape(14.dp),
                color = if (isSelected) AgroDarkGreen else MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isSelected) AgroDarkGreen else MaterialTheme.colorScheme.outline
                ),
                tonalElevation = if (isSelected) 2.dp else 0.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = lang.nativeLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun StatusBadge(
    status: EnquiryStatus,
    strings: AgroStrings,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val (bg, fg, icon) = when (status) {
        EnquiryStatus.PENDING -> Triple(StatusPendingBg, StatusPendingAmber, Icons.Default.Schedule)
        EnquiryStatus.CONTACTED -> Triple(StatusContactedBg, StatusContactedTeal, Icons.Default.SupportAgent)
        EnquiryStatus.COMPLETED -> Triple(StatusCompletedBg, StatusCompletedGreen, Icons.Default.CheckCircle)
    }

    Surface(
        modifier = modifier
            .then(
                if (onClick != null) {
                    Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onClick)
                } else {
                    Modifier
                }
            ),
        shape = RoundedCornerShape(20.dp),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = strings.statusName(status),
                style = MaterialTheme.typography.labelMedium,
                color = fg,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }
    }
}

@Composable
fun AvailabilityBadge(
    status: AvailabilityStatus,
    strings: AgroStrings,
    modifier: Modifier = Modifier
) {
    val (bg, fg) = when (status) {
        AvailabilityStatus.IN_STOCK -> StatusCompletedBg to StatusCompletedGreen
        AvailabilityStatus.LIMITED_STOCK -> StatusPendingBg to StatusPendingAmber
        AvailabilityStatus.ON_ORDER -> Color(0xFFE8EAF6) to Color(0xFF283593)
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = bg
    ) {
        Text(
            text = strings.availabilityName(status),
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            maxLines = 1
        )
    }
}

@Composable
fun SafetyAdvisoryCard(
    strings: AgroStrings,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AgroWarmYellowContainer),
        border = BorderStroke(1.dp, AgroHarvestYellow.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AgroHarvestYellow.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.HealthAndSafety,
                    contentDescription = strings.safetyAdvisoryTitle,
                    tint = Color(0xFF5D4037),
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = strings.safetyAdvisoryTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color(0xFF3E2700),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = strings.safetyAdvisoryBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF4E342E)
                )
            }
        }
    }
}

@Composable
fun WhatsappConfigDialog(
    currentNumber: String,
    isPlaceholder: Boolean,
    strings: AgroStrings,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit,
    onResetPlaceholder: () -> Unit
) {
    val initialTenDigits = remember(currentNumber) {
        val digits = currentNumber.filter { it.isDigit() }
        if (digits.length == 12 && digits.startsWith("91")) digits.substring(2) else ""
    }
    var numberInput by remember(currentNumber) { mutableStateOf(initialTenDigits) }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Default.Phone,
                contentDescription = strings.whatsappConfigTitle,
                tint = AgroDarkGreen
            )
        },
        title = {
            Text(
                text = strings.whatsappConfigTitle,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (isPlaceholder) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AgroWarmYellowContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = Color(0xFF5D4037),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = strings.whatsappPlaceholderNotice,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF3E2700)
                            )
                        }
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AgroSoftGreenContainer
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.whatsappCurrentLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = AgroForestGreen
                            )
                            Text(
                                text = WhatsappHelper.formatDisplayNumber(currentNumber),
                                style = MaterialTheme.typography.titleSmall,
                                color = AgroForestGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = numberInput,
                    onValueChange = { raw ->
                        val filtered = raw.filter { it.isDigit() }.take(10)
                        numberInput = filtered
                        showError = false
                    },
                    label = { Text(strings.whatsappNumberLabel) },
                    placeholder = { Text(strings.whatsappNumberHint) },
                    prefix = { Text("+91 ") },
                    singleLine = true,
                    isError = showError,
                    supportingText = if (showError) {
                        { Text(strings.invalidWhatsappError) }
                    } else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("whatsapp_config_input")
                )

                if (!isPlaceholder) {
                    OutlinedButton(
                        onClick = {
                            onResetPlaceholder()
                            onDismiss()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(strings.usePlaceholderBtn)
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val normalized = WhatsappHelper.normalizeTenDigitMobile(numberInput)
                    if (normalized == null) {
                        showError = true
                    } else {
                        onSave(normalized)
                        onDismiss()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = AgroDarkGreen),
                modifier = Modifier.testTag("save_whatsapp_button")
            ) {
                Text(strings.saveNumberBtn)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.closeBtn)
            }
        }
    )
}
