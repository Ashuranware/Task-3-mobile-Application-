package com.example

import com.example.data.local.EnquiryEntity
import com.example.data.local.FarmerPreferences
import com.example.data.repository.SampleCatalog
import com.example.i18n.AgroLocalization
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.EnquiryCartItem
import com.example.model.EnquiryStatus
import com.example.model.ProductCategory
import com.example.util.WhatsappHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AgroSathiUnitTest {

    @Test
    fun sampleCatalog_contains16ProductsAcrossAllCategoriesAndCrops() {
        val products = SampleCatalog.products
        assertTrue(products.size >= 12)
        assertEquals(16, products.size)
        ProductCategory.mainCategories.forEach { category ->
            assertTrue(
                "Missing products for $category",
                products.any { it.category == category }
            )
        }
        CropType.selectableCrops.forEach { crop ->
            assertTrue(
                "Missing products for $crop",
                products.any { it.crops.contains(crop) }
            )
        }
    }

    @Test
    fun sampleCatalog_allProductsHaveLocalizedTextAndPositivePrices() {
        SampleCatalog.products.forEach { product ->
            assertTrue(product.samplePriceInr > 0)
            AppLanguage.entries.forEach { lang ->
                assertTrue(product.name.get(lang).isNotBlank())
                assertTrue(product.shortDescription.get(lang).isNotBlank())
                assertTrue(product.generalUsageInfo.get(lang).isNotBlank())
                assertTrue(product.unitLabel.get(lang).isNotBlank())
            }
        }
    }

    @Test
    fun localization_supportsEnglishHindiAndMarathi() {
        val en = AgroLocalization.forLanguage(AppLanguage.ENGLISH)
        val hi = AgroLocalization.forLanguage(AppLanguage.HINDI)
        val mr = AgroLocalization.forLanguage(AppLanguage.MARATHI)

        assertEquals("AgroSathi", en.appName)
        assertEquals("Smart Farming, Better Future", en.tagline)
        assertEquals("Ranware Agro Agency", en.agencyName)
        assertTrue(hi.continueBtn.isNotBlank() && hi.continueBtn != en.continueBtn)
        assertTrue(mr.continueBtn.isNotBlank() && mr.continueBtn != en.continueBtn)
        assertEquals("कपास", hi.cropName(CropType.COTTON))
        assertEquals("कापूस", mr.cropName(CropType.COTTON))
    }

    @Test
    fun whatsappHelper_validatesIndianMobilesAndPlaceholderState() {
        assertTrue(WhatsappHelper.isPlaceholder(FarmerPreferences.PLACEHOLDER_WHATSAPP_NUMBER))
        assertFalse(WhatsappHelper.isPlaceholder("919876543210"))

        assertEquals("9876543210", WhatsappHelper.normalizeTenDigitMobile("9876543210"))
        assertEquals("9876543210", WhatsappHelper.normalizeTenDigitMobile("+91 98765-43210"))
        assertEquals("9876543210", WhatsappHelper.normalizeTenDigitMobile("09876543210"))
        assertNull(WhatsappHelper.normalizeTenDigitMobile("1234567890")) // must start with 6-9
        assertNull(WhatsappHelper.normalizeTenDigitMobile("98765"))
        assertNull(WhatsappHelper.normalizeTenDigitMobile(""))
    }

    @Test
    fun whatsappHelper_buildsReadableCartAndHistoryMessages() {
        val product = SampleCatalog.getById("seed_cotton_bg2")
        assertNotNull(product)
        val cartMessage = WhatsappHelper.buildCartEnquiryMessage(
            farmerName = "Rajesh Deshmukh",
            farmerMobile = "9876543210",
            crop = CropType.COTTON,
            cartItems = listOf(EnquiryCartItem(product!!, 2)),
            notes = "Gaigaon 4 acres",
            language = AppLanguage.ENGLISH
        )
        assertTrue(cartMessage.contains("Ranware Agro Agency"))
        assertTrue(cartMessage.contains("Rajesh Deshmukh"))
        assertTrue(cartMessage.contains("Cotton"))
        assertTrue(cartMessage.contains("x2"))
        assertTrue(cartMessage.contains("Gaigaon 4 acres"))

        val entity = EnquiryEntity(
            id = 7L,
            farmerName = "Anita Kale",
            farmerMobile = "9800000003",
            selectedCrop = CropType.PIGEON_PEA.name,
            productIdsCsv = "seed_tur_bsmr736",
            productNamesSummary = "BSMR-736 Pigeon Pea (Tur) Seed (x2)",
            itemCount = 2,
            estimatedSampleTotalInr = 2840,
            notes = "Akola",
            status = EnquiryStatus.PENDING.name,
            createdAtMillis = 1700000000000L
        )
        val historyMessage = WhatsappHelper.buildHistoryEnquiryMessage(entity, AppLanguage.ENGLISH)
        assertTrue(historyMessage.contains("#7"))
        assertTrue(historyMessage.contains("Anita Kale"))
    }

    @Test
    fun enquiryStatus_cyclesCorrectly() {
        assertEquals(EnquiryStatus.CONTACTED, EnquiryStatus.PENDING.next())
        assertEquals(EnquiryStatus.COMPLETED, EnquiryStatus.CONTACTED.next())
        assertEquals(EnquiryStatus.PENDING, EnquiryStatus.COMPLETED.next())
    }
}
