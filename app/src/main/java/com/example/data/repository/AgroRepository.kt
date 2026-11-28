package com.example.data.repository

import com.example.data.local.EnquiryDao
import com.example.data.local.EnquiryEntity
import com.example.data.local.FarmerPreferences
import com.example.model.AgroProduct
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.EnquiryCartItem
import com.example.model.EnquiryStatus
import com.example.model.FarmerProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class AgroRepository(
    private val enquiryDao: EnquiryDao,
    private val preferences: FarmerPreferences
) {
    val products: List<AgroProduct> = SampleCatalog.products

    val enquiriesFlow: Flow<List<EnquiryEntity>> = enquiryDao.getAllEnquiries()
    val farmerProfileFlow: Flow<FarmerProfile> = preferences.farmerProfileFlow
    val whatsappNumberFlow: Flow<String> = preferences.whatsappNumberFlow

    suspend fun ensureSampleEnquiriesSeeded() {
        val alreadySeeded = preferences.hasSeededSamplesFlow.first()
        if (!alreadySeeded && enquiryDao.countEnquiries() == 0) {
            enquiryDao.insertAll(SampleCatalog.createSampleSeedEnquiries())
            preferences.markSamplesSeeded()
        } else if (!alreadySeeded) {
            preferences.markSamplesSeeded()
        }
    }

    suspend fun saveFarmerProfile(name: String, mobile: String, language: AppLanguage) {
        preferences.saveFarmerProfile(name, mobile, language)
    }

    suspend fun setLanguage(language: AppLanguage) {
        preferences.setLanguage(language)
    }

    suspend fun saveWhatsappNumber(tenDigitNumber: String) {
        preferences.saveWhatsappNumber(tenDigitNumber)
    }

    suspend fun resetWhatsappPlaceholder() {
        preferences.resetWhatsappPlaceholder()
    }

    suspend fun submitEnquiry(
        farmerName: String,
        farmerMobile: String,
        selectedCrop: CropType,
        cartItems: List<EnquiryCartItem>,
        notes: String,
        language: AppLanguage
    ): Long {
        val productIdsCsv = cartItems.joinToString(",") { it.product.id }
        val summary = cartItems.joinToString(", ") { "${it.product.name.get(language)} (x${it.quantity})" }
        val itemCount = cartItems.sumOf { it.quantity }
        val totalInr = cartItems.sumOf { it.product.samplePriceInr * it.quantity }

        val entity = EnquiryEntity(
            farmerName = farmerName.trim(),
            farmerMobile = farmerMobile.trim(),
            selectedCrop = selectedCrop.name,
            productIdsCsv = productIdsCsv,
            productNamesSummary = summary,
            itemCount = itemCount,
            estimatedSampleTotalInr = totalInr,
            notes = notes.trim(),
            status = EnquiryStatus.PENDING.name,
            createdAtMillis = System.currentTimeMillis(),
            isSampleSeed = false
        )
        return enquiryDao.insertEnquiry(entity)
    }

    suspend fun updateEnquiryStatus(id: Long, newStatus: EnquiryStatus) {
        enquiryDao.updateStatus(id, newStatus.name)
    }

    suspend fun deleteEnquiry(id: Long) {
        enquiryDao.deleteById(id)
    }
}
