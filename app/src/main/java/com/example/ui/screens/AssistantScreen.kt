package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.i18n.AgroLocalization
import com.example.i18n.AgroStrings
import com.example.model.AgroProduct
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.ProductCategory
import com.example.ui.AgroUiState
import com.example.ui.components.AvailabilityBadge
import com.example.ui.components.SafetyAdvisoryCard
import com.example.ui.components.categoryAccentColor
import com.example.ui.components.categoryIcon
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroHarvestYellow
import com.example.ui.theme.AgroSoftGreenContainer

@Composable
fun AssistantScreen(
    uiState: AgroUiState,
    onSelectCrop: (CropType) -> Unit,
    onSelectCategory: (ProductCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onResetFilters: () -> Unit,
    onAddToCart: (AgroProduct) -> Unit,
    onDecrementFromCart: (String) -> Unit,
    onRemoveFromCart: (String) -> Unit,
    onSubmitEnquiry: (
        farmerName: String,
        farmerMobile: String,
        crop: CropType,
        notes: String,
        onSaved: (String) -> Unit
    ) -> Unit,
    onLaunchWhatsappWithMessage: (String) -> Unit,
    onNavigateToReports: () -> Unit,
    modifier: Modifier = Modifier
) {
    val language = uiState.profile.language
    val strings = remember(language) { AgroLocalization.forLanguage(language) }

    var detailProduct by remember { mutableStateOf<AgroProduct?>(null) }
    var showEnquirySheet by remember { mutableStateOf(false) }
    var savedWhatsappMessage by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = if (uiState.totalCartItems > 0) 96.dp else 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = strings.assistantTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.assistantSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text(strings.searchProductsHint) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = strings.searchProductsHint,
                            tint = AgroDarkGreen
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onSearchChange("") },
                                modifier = Modifier.testTag("assistant_clear_search")
                            ) {
                                Icon(Icons.Default.Clear, contentDescription = strings.closeBtn)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = AgroDarkGreen
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("assistant_search_input")
                )
            }

            // Step 1: Select Crop
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = strings.stepSelectCrop,
                        style = MaterialTheme.typography.labelLarge,
                        color = AgroForestGreen,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(CropType.entries) { crop ->
                            val isSelected = uiState.selectedCrop == crop
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectCrop(crop) },
                                label = { Text(strings.cropName(crop)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AgroDarkGreen,
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.testTag("crop_chip_${crop.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Step 2: Select Product Type
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = strings.stepSelectCategory,
                        style = MaterialTheme.typography.labelLarge,
                        color = AgroForestGreen,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(ProductCategory.entries) { category ->
                            val isSelected = uiState.selectedCategory == category
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectCategory(category) },
                                label = { Text(strings.categoryName(category)) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = categoryIcon(category),
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AgroSoftGreenContainer,
                                    selectedLabelColor = AgroForestGreen,
                                    selectedLeadingIconColor = AgroForestGreen
                                ),
                                modifier = Modifier.testTag("category_chip_${category.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Safety Notice
            item {
                SafetyAdvisoryCard(strings = strings)
            }

            // Catalog Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.stepExploreProducts,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = AgroSoftGreenContainer
                    ) {
                        Text(
                            text = "${uiState.filteredProducts.size} ${strings.productsCountSuffix}",
                            style = MaterialTheme.typography.labelMedium,
                            color = AgroForestGreen,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Empty Search State or Product List
            if (uiState.filteredProducts.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("empty_search_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.SearchOff,
                                contentDescription = strings.emptySearchTitle,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = strings.emptySearchTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.emptySearchSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = onResetFilters,
                                modifier = Modifier.testTag("reset_filters_button")
                            ) {
                                Text(strings.resetFilters)
                            }
                        }
                    }
                }
            } else {
                items(
                    items = uiState.filteredProducts,
                    key = { it.id }
                ) { product ->
                    val qty = uiState.enquiryCart.firstOrNull { it.product.id == product.id }?.quantity ?: 0
                    ProductCatalogCard(
                        product = product,
                        quantityInCart = qty,
                        language = language,
                        strings = strings,
                        onOpenDetails = { detailProduct = product },
                        onAdd = { onAddToCart(product) },
                        onDecrement = { onDecrementFromCart(product.id) }
                    )
                }
            }
        }

        // Floating Docked Enquiry Cart Bar
        AnimatedVisibility(
            visible = uiState.totalCartItems > 0,
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .widthIn(max = 720.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("enquiry_cart_bar"),
                shape = RoundedCornerShape(20.dp),
                color = AgroForestGreen,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBag,
                            contentDescription = null,
                            tint = AgroHarvestYellow
                        )
                        Column {
                            Text(
                                text = "${uiState.totalCartItems} ${strings.itemsSelected}",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${strings.sampleEstTotal}: ₹${uiState.cartSampleTotalInr}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                    Button(
                        onClick = { showEnquirySheet = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AgroHarvestYellow,
                            contentColor = Color(0xFF212121)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("review_submit_enquiry_btn")
                    ) {
                        Text(
                            text = strings.reviewAndSubmit,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    // Product Detail Sheet
    detailProduct?.let { product ->
        val qty = uiState.enquiryCart.firstOrNull { it.product.id == product.id }?.quantity ?: 0
        ProductDetailBottomSheet(
            product = product,
            quantityInCart = qty,
            language = language,
            strings = strings,
            onDismiss = { detailProduct = null },
            onAddProduct = { onAddToCart(product) },
            onDecrementProduct = { onDecrementFromCart(product.id) }
        )
    }

    // Enquiry Review & Submit Sheet
    if (showEnquirySheet) {
        EnquirySubmitBottomSheet(
            cartItems = uiState.enquiryCart,
            initialCrop = uiState.selectedCrop,
            profile = uiState.profile,
            language = language,
            strings = strings,
            onDismiss = { showEnquirySheet = false },
            onIncrement = onAddToCart,
            onDecrement = onDecrementFromCart,
            onRemove = onRemoveFromCart,
            onSubmitLocal = { name, mobile, crop, notes ->
                onSubmitEnquiry(name, mobile, crop, notes) { formattedMessage ->
                    showEnquirySheet = false
                    savedWhatsappMessage = formattedMessage
                }
            },
            onSendWhatsappDirect = { name, mobile, crop, notes ->
                onSubmitEnquiry(name, mobile, crop, notes) { formattedMessage ->
                    showEnquirySheet = false
                    onLaunchWhatsappWithMessage(formattedMessage)
                }
            }
        )
    }

    // Confirmation Dialog after Local Enquiry Save
    savedWhatsappMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { savedWhatsappMessage = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = strings.enquirySavedTitle,
                    tint = AgroDarkGreen,
                    modifier = Modifier.size(36.dp)
                )
            },
            title = {
                Text(
                    text = strings.enquirySavedTitle,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(strings.enquirySavedMessage)
            },
            confirmButton = {
                Button(
                    onClick = {
                        savedWhatsappMessage = null
                        onLaunchWhatsappWithMessage(msg)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AgroDarkGreen),
                    modifier = Modifier.testTag("confirm_send_whatsapp_btn")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(strings.sendOnWhatsappBtn)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        savedWhatsappMessage = null
                        onNavigateToReports()
                    },
                    modifier = Modifier.testTag("confirm_view_reports_btn")
                ) {
                    Text(strings.viewReports)
                }
            }
        )
    }
}

@Composable
private fun ProductCatalogCard(
    product: AgroProduct,
    quantityInCart: Int,
    language: AppLanguage,
    strings: AgroStrings,
    onOpenDetails: () -> Unit,
    onAdd: () -> Unit,
    onDecrement: () -> Unit
) {
    val accent = categoryAccentColor(product.category)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onOpenDetails)
            .testTag("product_card_${product.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (quantityInCart > 0) 1.5.dp else 1.dp,
            color = if (quantityInCart > 0) AgroDarkGreen else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(accent.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = categoryIcon(product.category),
                            contentDescription = strings.categoryName(product.category),
                            tint = accent,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = strings.categoryName(product.category),
                            style = MaterialTheme.typography.labelSmall,
                            color = accent,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = product.name.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                AvailabilityBadge(status = product.availability, strings = strings)
            }

            Text(
                text = product.shortDescription.get(language),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "${strings.relevantCropsLabel}: ${product.crops.joinToString(", ") { strings.cropName(it) }}",
                style = MaterialTheme.typography.labelMedium,
                color = AgroForestGreen,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "₹${product.samplePriceInr}",
                        style = MaterialTheme.typography.titleMedium,
                        color = AgroDarkGreen,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = product.unitLabel.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onOpenDetails,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(42.dp)
                            .testTag("details_btn_${product.id}")
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(strings.viewDetails, style = MaterialTheme.typography.labelMedium)
                    }

                    if (quantityInCart == 0) {
                        Button(
                            onClick = onAdd,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AgroDarkGreen),
                            modifier = Modifier
                                .height(42.dp)
                                .testTag("add_btn_${product.id}")
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(strings.addToEnquiry, style = MaterialTheme.typography.labelLarge)
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AgroSoftGreenContainer,
                            border = BorderStroke(1.dp, AgroDarkGreen)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.height(42.dp)
                            ) {
                                IconButton(
                                    onClick = onDecrement,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .testTag("dec_btn_${product.id}")
                                ) {
                                    Icon(Icons.Default.Remove, contentDescription = strings.removeLabel, tint = AgroForestGreen, modifier = Modifier.size(18.dp))
                                }
                                Text(
                                    text = "$quantityInCart",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = AgroForestGreen,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                                IconButton(
                                    onClick = onAdd,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .testTag("inc_btn_${product.id}")
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = strings.addToEnquiry, tint = AgroForestGreen, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
