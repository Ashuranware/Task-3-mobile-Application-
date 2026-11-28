package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.data.local.EnquiryEntity
import com.example.data.local.FarmerPreferences
import com.example.i18n.AgroLocalization
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.EnquiryCartItem

object WhatsappHelper {

    fun isPlaceholder(number: String): Boolean =
        number.isBlank() || number.contains("X", ignoreCase = true) || number == FarmerPreferences.PLACEHOLDER_WHATSAPP_NUMBER

    fun formatDisplayNumber(number: String): String {
        if (isPlaceholder(number)) return "+91-XXXXXXXXXX (Placeholder)"
        val digits = number.filter { it.isDigit() }
        return if (digits.length == 12 && digits.startsWith("91")) {
            "+91 ${digits.substring(2, 7)} ${digits.substring(7)}"
        } else {
            "+$digits"
        }
    }

    fun normalizeTenDigitMobile(raw: String): String? {
        val digits = raw.filter { it.isDigit() }
        val tenDigits = when {
            digits.length == 10 -> digits
            digits.length == 12 && digits.startsWith("91") -> digits.substring(2)
            digits.length == 11 && digits.startsWith("0") -> digits.substring(1)
            else -> return null
        }
        return if (tenDigits.firstOrNull() in listOf('6', '7', '8', '9')) tenDigits else null
    }

    fun buildCartEnquiryMessage(
        farmerName: String,
        farmerMobile: String,
        crop: CropType,
        cartItems: List<EnquiryCartItem>,
        notes: String,
        language: AppLanguage
    ): String {
        val strings = AgroLocalization.forLanguage(language)
        val total = cartItems.sumOf { it.product.samplePriceInr * it.quantity }
        val itemsText = cartItems.joinToString("\n") { item ->
            "• ${item.product.name.get(language)} x${item.quantity} (₹${item.product.samplePriceInr})"
        }
        return buildString {
            appendLine("Namaskar ${strings.agencyName} (${strings.agencyLocation}),")
            appendLine("AgroSathi Enquiry:")
            appendLine("Farmer: $farmerName")
            appendLine("Mobile: $farmerMobile")
            appendLine("Crop: ${strings.cropName(crop)}")
            appendLine("Products:")
            appendLine(itemsText)
            appendLine("Sample Est. Value: ₹$total")
            if (notes.isNotBlank()) {
                appendLine("Notes: $notes")
            }
            append("Sent via AgroSathi Smart Farming Assistant")
        }
    }

    fun buildHistoryEnquiryMessage(
        enquiry: EnquiryEntity,
        language: AppLanguage
    ): String {
        val strings = AgroLocalization.forLanguage(language)
        val crop = CropType.fromName(enquiry.selectedCrop)
        return buildString {
            appendLine("Namaskar ${strings.agencyName},")
            appendLine("Follow-up on AgroSathi Enquiry #${enquiry.id}:")
            appendLine("Farmer: ${enquiry.farmerName} (${enquiry.farmerMobile})")
            appendLine("Crop: ${strings.cropName(crop)}")
            appendLine("Products: ${enquiry.productNamesSummary}")
            appendLine("Status: ${enquiry.status}")
            if (enquiry.notes.isNotBlank()) {
                appendLine("Notes: ${enquiry.notes}")
            }
        }
    }

    fun buildGeneralAgencyMessage(
        farmerName: String,
        farmerMobile: String,
        language: AppLanguage
    ): String {
        val strings = AgroLocalization.forLanguage(language)
        return buildString {
            appendLine("Namaskar ${strings.agencyName} (${strings.agencyLocation}),")
            if (farmerName.isNotBlank()) {
                appendLine("I am $farmerName ($farmerMobile) connecting via AgroSathi.")
            } else {
                appendLine("Connecting via AgroSathi Smart Farming Assistant.")
            }
            append("Please share availability and expert guidance for agricultural inputs.")
        }
    }

    fun buildOfficialWhatsappUri(rawWhatsappNumber: String, message: String): Uri? {
        if (isPlaceholder(rawWhatsappNumber)) return null
        val digits = rawWhatsappNumber.filter { it.isDigit() }
        if (digits.length < 10) return null
        val e164Digits = if (digits.length == 10) "91$digits" else digits
        return Uri.parse("https://wa.me/$e164Digits?text=${Uri.encode(message)}")
    }

    fun launchWhatsappIntent(
        context: Context,
        rawWhatsappNumber: String,
        message: String
    ): LaunchResult {
        val uri = buildOfficialWhatsappUri(rawWhatsappNumber, message)
            ?: return LaunchResult.NeedsConfiguration
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            LaunchResult.Launched
        } catch (_: ActivityNotFoundException) {
            LaunchResult.NoAppAvailable
        }
    }

    sealed class LaunchResult {
        data object Launched : LaunchResult()
        data object NeedsConfiguration : LaunchResult()
        data object NoAppAvailable : LaunchResult()
    }
}
