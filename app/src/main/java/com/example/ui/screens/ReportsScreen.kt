package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.EnquiryEntity
import com.example.i18n.AgroLocalization
import com.example.i18n.AgroStrings
import com.example.model.CropType
import com.example.model.EnquiryStatus
import com.example.ui.AgroUiState
import com.example.ui.components.StatusBadge
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroHarvestYellow
import com.example.ui.theme.AgroLeafGreen
import com.example.ui.theme.AgroSoftGreenContainer
import com.example.ui.theme.AgroWarmYellowContainer
import com.example.ui.theme.StatusCompletedGreen
import com.example.ui.theme.StatusContactedTeal
import com.example.ui.theme.StatusPendingAmber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReportsScreen(
    uiState: AgroUiState,
    onFilterStatus: (EnquiryStatus?) -> Unit,
    onCycleStatus: (EnquiryEntity) -> Unit,
    onDeleteEnquiry: (Long) -> Unit,
    onWhatsappFollowUp: (EnquiryEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val language = uiState.profile.language
    val strings = remember(language) { AgroLocalization.forLanguage(language) }

    val totalEnquiries = uiState.enquiries.size
    val totalProductsSelected = uiState.enquiries.sumOf { it.itemCount }
    val pendingCount = uiState.enquiries.count { EnquiryStatus.fromName(it.status) == EnquiryStatus.PENDING }
    val contactedCount = uiState.enquiries.count { EnquiryStatus.fromName(it.status) == EnquiryStatus.CONTACTED }
    val completedCount = uiState.enquiries.count { EnquiryStatus.fromName(it.status) == EnquiryStatus.COMPLETED }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings.reportsTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = AgroWarmYellowContainer,
                        border = BorderStroke(1.dp, AgroHarvestYellow.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = Color(0xFF5D4037),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = strings.reportsSampleNotice,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF3E2700)
                            )
                        }
                    }
                }
            }

            // Summary KPI Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ReportKpiCard(
                        title = strings.totalSubmittedLabel,
                        value = "$totalEnquiries",
                        icon = Icons.Default.Assessment,
                        accent = AgroDarkGreen,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reports_total_enquiries")
                    )
                    ReportKpiCard(
                        title = strings.productsSelectedLabel,
                        value = "$totalProductsSelected",
                        icon = Icons.Default.ShoppingBag,
                        accent = AgroLeafGreen,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reports_total_products")
                    )
                }
            }

            // Visual Charts Card 1: Status Breakdown
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = strings.statusBreakdownTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        val segments = listOf(
                            Triple(strings.statusPending, pendingCount, StatusPendingAmber),
                            Triple(strings.statusContacted, contactedCount, StatusContactedTeal),
                            Triple(strings.statusCompleted, completedCount, StatusCompletedGreen)
                        )

                        // Custom Compose Canvas segmented bar
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(20.dp)
                        ) {
                            val total = segments.sumOf { it.second }.coerceAtLeast(1)
                            var currentX = 0f
                            val corner = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                            drawRoundRect(
                                color = Color(0xFFEAEFEA),
                                topLeft = Offset.Zero,
                                size = size,
                                cornerRadius = corner
                            )
                            if (segments.sumOf { it.second } > 0) {
                                segments.forEach { (_, count, color) ->
                                    if (count > 0) {
                                        val segWidth = (count.toFloat() / total.toFloat()) * size.width
                                        drawRect(
                                            color = color,
                                            topLeft = Offset(currentX, 0f),
                                            size = Size(segWidth, size.height)
                                        )
                                        currentX += segWidth
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            segments.forEach { (label, count, color) ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .clip(CircleShape)
                                            .background(color)
                                    )
                                    Text(
                                        text = "$label: $count",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Visual Charts Card 2: Enquiries by Crop
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = strings.categoryDemandTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        val cropCounts = CropType.selectableCrops.map { crop ->
                            crop to uiState.enquiries.count { CropType.fromName(it.selectedCrop) == crop }
                        }
                        val maxCount = cropCounts.maxOfOrNull { it.second }?.coerceAtLeast(1) ?: 1

                        cropCounts.forEach { (crop, count) ->
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = strings.cropName(crop),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "$count",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = AgroForestGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Canvas(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                ) {
                                    val corner = CornerRadius(5.dp.toPx(), 5.dp.toPx())
                                    drawRoundRect(
                                        color = Color(0xFFE8F2E9),
                                        size = size,
                                        cornerRadius = corner
                                    )
                                    val ratio = count.toFloat() / maxCount.toFloat()
                                    if (ratio > 0f) {
                                        drawRoundRect(
                                            color = AgroLeafGreen,
                                            size = Size(size.width * ratio, size.height),
                                            cornerRadius = corner
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Enquiry History Header & Status Filters
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.enquiryHistoryTitle,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.tapStatusToUpdate,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = uiState.reportStatusFilter == null,
                                onClick = { onFilterStatus(null) },
                                label = { Text(strings.allFilter) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AgroDarkGreen,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                        items(EnquiryStatus.entries) { status ->
                            FilterChip(
                                selected = uiState.reportStatusFilter == status,
                                onClick = { onFilterStatus(status) },
                                label = { Text(strings.statusName(status)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AgroSoftGreenContainer,
                                    selectedLabelColor = AgroForestGreen
                                ),
                                modifier = Modifier.testTag("report_filter_${status.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Enquiry History List or Empty State
            if (uiState.filteredReports.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("empty_reports_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_empty_enquiry),
                                contentDescription = strings.noEnquiriesYet,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(110.dp)
                                    .clip(CircleShape)
                            )
                            Text(
                                text = if (uiState.enquiries.isEmpty()) strings.noEnquiriesYet else strings.noMatchingReports,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.noEnquiriesTip,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.filteredReports,
                    key = { it.id }
                ) { enquiry ->
                    EnquiryHistoryCard(
                        enquiry = enquiry,
                        strings = strings,
                        onCycleStatus = { onCycleStatus(enquiry) },
                        onDelete = { onDeleteEnquiry(enquiry.id) },
                        onWhatsapp = { onWhatsappFollowUp(enquiry) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ReportKpiCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun EnquiryHistoryCard(
    enquiry: EnquiryEntity,
    strings: AgroStrings,
    onCycleStatus: () -> Unit,
    onDelete: () -> Unit,
    onWhatsapp: () -> Unit
) {
    val crop = CropType.fromName(enquiry.selectedCrop)
    val status = EnquiryStatus.fromName(enquiry.status)
    val dateStr = remember(enquiry.createdAtMillis) {
        SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(enquiry.createdAtMillis))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("report_card_${enquiry.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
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
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = enquiry.farmerName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (enquiry.isSampleSeed) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = AgroWarmYellowContainer
                            ) {
                                Text(
                                    text = strings.sampleDataTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF3E2700),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = "+91 ${enquiry.farmerMobile} • $dateStr",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                StatusBadge(
                    status = status,
                    strings = strings,
                    onClick = onCycleStatus,
                    modifier = Modifier.testTag("status_badge_${enquiry.id}")
                )
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = AgroSoftGreenContainer.copy(alpha = 0.55f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = strings.cropName(crop),
                            style = MaterialTheme.typography.labelLarge,
                            color = AgroForestGreen,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${enquiry.itemCount} ${strings.productsCountSuffix} • ₹${enquiry.estimatedSampleTotalInr}",
                            style = MaterialTheme.typography.labelLarge,
                            color = AgroForestGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = enquiry.productNamesSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (enquiry.notes.isNotBlank()) {
                        Text(
                            text = enquiry.notes,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onWhatsapp,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.height(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Chat,
                        contentDescription = strings.sendOnWhatsappBtn,
                        tint = AgroDarkGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(strings.whatsappAgency, style = MaterialTheme.typography.labelMedium, color = AgroDarkGreen)
                }

                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.testTag("delete_enquiry_${enquiry.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = strings.deleteEnquiry,
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
