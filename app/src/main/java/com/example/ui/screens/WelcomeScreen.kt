package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.i18n.AgroLocalization
import com.example.model.AppLanguage
import com.example.model.FarmerProfile
import com.example.ui.components.LanguageSelectorRow
import com.example.ui.theme.AgroDarkGreen
import com.example.ui.theme.AgroForestGreen
import com.example.ui.theme.AgroHarvestYellow
import com.example.ui.theme.AgroMintSurface
import com.example.ui.theme.AgroSoftGreenContainer
import com.example.ui.theme.AgroWarmYellowContainer
import com.example.util.WhatsappHelper

@Composable
fun WelcomeScreen(
    currentProfile: FarmerProfile,
    onSelectLanguage: (AppLanguage) -> Unit,
    onContinue: (name: String, mobile: String, language: AppLanguage) -> Unit
) {
    val language = currentProfile.language
    val strings = remember(language) { AgroLocalization.forLanguage(language) }
    val focusManager = LocalFocusManager.current

    var nameInput by rememberSaveable(currentProfile.name) { mutableStateOf(currentProfile.name) }
    var mobileInput by rememberSaveable(currentProfile.mobileNumber) { mutableStateOf(currentProfile.mobileNumber) }
    var nameError by rememberSaveable { mutableStateOf(false) }
    var mobileError by rememberSaveable { mutableStateOf(false) }

    fun validateAndProceed() {
        val trimmedName = nameInput.trim()
        val normalizedMobile = WhatsappHelper.normalizeTenDigitMobile(mobileInput)
        nameError = trimmedName.isEmpty()
        mobileError = normalizedMobile == null
        if (!nameError && normalizedMobile != null) {
            focusManager.clearFocus()
            onContinue(trimmedName, normalizedMobile, language)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Illustrated Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_welcome_farm),
                    contentDescription = strings.appName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xAA0D5219),
                                    Color(0x550D5219),
                                    Color(0xDD0D5219)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = AgroHarvestYellow,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${strings.agencyName} • ${strings.agencyLocation}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.padding(bottom = 18.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(68.dp),
                            shape = CircleShape,
                            color = AgroForestGreen,
                            border = BorderStroke(2.5.dp, AgroHarvestYellow),
                            shadowElevation = 6.dp
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.agro_sathi_logo),
                                contentDescription = strings.appName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        }
                        Column {
                            Text(
                                text = strings.appName,
                                style = MaterialTheme.typography.displaySmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.tagline,
                                style = MaterialTheme.typography.titleSmall,
                                color = AgroWarmYellowContainer
                            )
                        }
                    }
                }
            }

            // Main Form Card overlapping banner slightly
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .offset(y = (-20).dp)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = strings.welcomeHeading,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strings.welcomeSubheading,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Language Switcher
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = strings.selectLanguage,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            LanguageSelectorRow(
                                selectedLanguage = language,
                                onSelectLanguage = onSelectLanguage
                            )
                        }

                        // Farmer Name Input
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = {
                                nameInput = it
                                nameError = false
                            },
                            label = { Text(strings.farmerNameLabel) },
                            placeholder = { Text(strings.farmerNameHint) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = strings.farmerNameLabel,
                                    tint = AgroDarkGreen
                                )
                            },
                            singleLine = true,
                            isError = nameError,
                            supportingText = if (nameError) {
                                { Text(strings.errorEmptyName) }
                            } else null,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words,
                                imeAction = ImeAction.Next
                            ),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AgroDarkGreen,
                                focusedLabelColor = AgroDarkGreen
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("farmer_name_input")
                        )

                        // Mobile Number Input
                        OutlinedTextField(
                            value = mobileInput,
                            onValueChange = { raw ->
                                mobileInput = raw.filter { it.isDigit() }.take(10)
                                mobileError = false
                            },
                            label = { Text(strings.mobileNumberLabel) },
                            placeholder = { Text(strings.mobileNumberHint) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Phone,
                                    contentDescription = strings.mobileNumberLabel,
                                    tint = AgroDarkGreen
                                )
                            },
                            prefix = { Text("+91 ") },
                            singleLine = true,
                            isError = mobileError,
                            supportingText = if (mobileError) {
                                { Text(strings.errorInvalidMobile) }
                            } else null,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Phone,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = { validateAndProceed() }
                            ),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AgroDarkGreen,
                                focusedLabelColor = AgroDarkGreen
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("farmer_mobile_input")
                        )

                        Button(
                            onClick = { validateAndProceed() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("continue_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AgroDarkGreen,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = strings.continueBtn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = AgroSoftGreenContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, AgroDarkGreen.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.OfflinePin,
                            contentDescription = null,
                            tint = AgroForestGreen,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = strings.offlineSampleBadge,
                            style = MaterialTheme.typography.bodySmall,
                            color = AgroForestGreen,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
