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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.i18n.AgroStrings
import com.example.model.AgroProduct
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.EnquiryCartItem
import com.example.model.FarmerProfile
import com.example.ui.components.AvailabilityBadge
import com.example.ui.components.SafetyAdvisoryCard
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.categoryIcon
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroSoftGreenContainer
import com.example.util.WhatsappHelper

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProductDetailBottomSheet(
    product: AgroProduct,
    quantityInCart: Int,
    language: AppLanguage,
    strings: AgroStrings,
    onDismiss: () -> Unit,
    onAddProduct: () -> Unit,
    onDecrementProduct: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val accent = categoryAccentColor(product.category)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accent.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIcon(product.category),
                        contentDescription = strings.categoryName(product.category),
                        tint = accent,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.categoryName(product.category),
                        style = MaterialTheme.typography.labelLarge,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = product.name.get(language),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = strings.samplePricePrefix,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "₹${product.samplePriceInr} / ${product.unitLabel.get(language)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = AgroForestGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
                AvailabilityBadge(status = product.availability, strings = strings)
            }

            Text(
                text = product.shortDescription.get(language),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = strings.relevantCropsLabel,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    product.crops.forEach { crop ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = AgroSoftGreenContainer
                        ) {
                            Text(
                                text = strings.cropName(crop),
                                style = MaterialTheme.typography.labelMedium,
                                color = AgroForestGreen,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VerifiedUser,
                            contentDescription = null,
                            tint = AgroDarkGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.generalUsageTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = product.generalUsageInfo.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (product.isCropProtection) {
                SafetyAdvisoryCard(strings = strings)
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (quantityInCart == 0) {
                Button(
                    onClick = onAddProduct,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("detail_add_to_enquiry"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AgroDarkGreen)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(strings.addToEnquiry, style = MaterialTheme.typography.titleMedium)
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = AgroSoftGreenContainer,
                        border = BorderStroke(1.dp, AgroDarkGreen.copy(alpha = 0.3f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = onDecrementProduct) {
                                Icon(Icons.Default.Remove, contentDescription = strings.removeLabel, tint = AgroForestGreen)
                            }
                            Text(
                                text = "$quantityInCart ${strings.addedLabel}",
                                style = MaterialTheme.typography.titleSmall,
                                color = AgroForestGreen,
                                fontWeight = FontWeight.Bold
                            )
                            IconButton(onClick = onAddProduct) {
                                Icon(Icons.Default.Add, contentDescription = strings.addToEnquiry, tint = AgroForestGreen)
                            }
                        }
                    }
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.height(52.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(strings.closeBtn)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun EnquirySubmitBottomSheet(
    cartItems: List<EnquiryCartItem>,
    initialCrop: CropType,
    profile: FarmerProfile,
    language: AppLanguage,
    strings: AgroStrings,
    onDismiss: () -> Unit,
    onIncrement: (AgroProduct) -> Unit,
    onDecrement: (String) -> Unit,
    onRemove: (String) -> Unit,
    onSubmitLocal: (name: String, mobile: String, crop: CropType, notes: String) -> Unit,
    onSendWhatsappDirect: (name: String, mobile: String, crop: CropType, notes: String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var nameInput by remember(profile.name) { mutableStateOf(profile.name) }
    var mobileInput by remember(profile.mobileNumber) { mutableStateOf(profile.mobileNumber) }
    var selectedCrop by remember(initialCrop) {
        mutableStateOf(if (initialCrop == CropType.ALL) CropType.COTTON else initialCrop)
    }
    var notesInput by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }
    var mobileError by remember { mutableStateOf(false) }

    fun validate(): Boolean {
        val validName = nameInput.trim().isNotEmpty()
        val validMobile = WhatsappHelper.normalizeTenDigitMobile(mobileInput) != null
        nameError = !validName
        mobileError = !validMobile
        return validName && validMobile && cartItems.isNotEmpty()
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = strings.enquiryListTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            if (cartItems.isEmpty()) {
                Text(
                    text = strings.enquiryCartEmpty,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    cartItems.forEach { item ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.product.name.get(language),
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "₹${item.product.samplePriceInr} x ${item.quantity} = ₹${item.product.samplePriceInr * item.quantity}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = AgroForestGreen
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { onDecrement(item.product.id) },
                                        modifier = Modifier.size(38.dp)
                                    ) {
                                        Icon(Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(18.dp))
                                    }
                                    Text(
                                        text = "${item.quantity}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                    IconButton(
                                        onClick = { onIncrement(item.product) },
                                        modifier = Modifier.size(38.dp)
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                    }
                                    IconButton(
                                        onClick = { onRemove(item.product.id) },
                                        modifier = Modifier
                                            .size(38.dp)
                                            .testTag("remove_cart_item_${item.product.id}")
                                    ) {
                                        Icon(
                                            Icons.Default.DeleteOutline,
                                            contentDescription = strings.removeLabel,
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()

                val total = cartItems.sumOf { it.product.samplePriceInr * it.quantity }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${cartItems.sumOf { it.quantity }} ${strings.itemsSelected}",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        text = "${strings.sampleEstTotal}: ₹$total",
                        style = MaterialTheme.typography.titleMedium,
                        color = AgroForestGreen,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = strings.selectPrimaryCrop,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CropType.selectableCrops.forEach { crop ->
                            val isSelected = selectedCrop == crop
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedCrop = crop },
                                label = { Text(strings.cropName(crop)) },
                                leadingIcon = if (isSelected) {
                                    { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                } else null,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AgroSoftGreenContainer,
                                    selectedLabelColor = AgroForestGreen
                                )
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = nameInput,
                    onValueChange = {
                        nameInput = it
                        nameError = false
                    },
                    label = { Text(strings.farmerNameLabel) },
                    isError = nameError,
                    supportingText = if (nameError) { { Text(strings.errorEmptyName) } } else null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("enquiry_farmer_name")
                )

                OutlinedTextField(
                    value = mobileInput,
                    onValueChange = { raw ->
                        mobileInput = raw.filter { it.isDigit() }.take(10)
                        mobileError = false
                    },
                    label = { Text(strings.mobileNumberLabel) },
                    prefix = { Text("+91 ") },
                    isError = mobileError,
                    supportingText = if (mobileError) { { Text(strings.errorInvalidMobile) } } else null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("enquiry_farmer_mobile")
                )

                OutlinedTextField(
                    value = notesInput,
                    onValueChange = { notesInput = it },
                    label = { Text(strings.optionalNotesLabel) },
                    placeholder = { Text(strings.optionalNotesHint) },
                    singleLine = false,
                    maxLines = 2,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("enquiry_notes_input")
                )

                Button(
                    onClick = {
                        if (validate()) {
                            onSubmitLocal(nameInput.trim(), mobileInput.trim(), selectedCrop, notesInput.trim())
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("submit_enquiry_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AgroDarkGreen)
                ) {
                    Text(
                        text = strings.submitEnquiryBtn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = {
                        if (validate()) {
                            onSendWhatsappDirect(nameInput.trim(), mobileInput.trim(), selectedCrop, notesInput.trim())
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("sheet_whatsapp_button"),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, tint = AgroDarkGreen)
                    Spacer(Modifier.width(8.dp))
                    Text(strings.sendOnWhatsappBtn, color = AgroDarkGreen)
                }
            }
        }
    }
}
