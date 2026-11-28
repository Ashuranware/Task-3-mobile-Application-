package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AgroDatabase
import com.example.data.repository.SampleCatalog
import com.example.util.WhatsappHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AgroSathiRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun sampleCatalog_hasAtLeast12ProductsAcrossAllFourCategories() {
        val products = SampleCatalog.products
        assertTrue(products.size >= 12)
        assertTrue(products.any { it.category.name == "SEEDS" })
        assertTrue(products.any { it.category.name == "FERTILIZERS" })
        assertTrue(products.any { it.category.name == "PESTICIDES" })
        assertTrue(products.any { it.category.name == "INSECTICIDES" })
    }

    @Test
    fun whatsappHelper_placeholderAndOfficialUrlGeneration() {
        assertTrue(WhatsappHelper.isPlaceholder("91XXXXXXXXXX"))
        assertNull(WhatsappHelper.buildOfficialWhatsappUri("91XXXXXXXXXX", "Hello"))

        val normalized = WhatsappHelper.normalizeTenDigitMobile("9876543210")
        assertEquals("9876543210", normalized)
        assertNull(WhatsappHelper.normalizeTenDigitMobile("12345"))

        val uri = WhatsappHelper.buildOfficialWhatsappUri("919876543210", "Cotton enquiry")
        assertNotNull(uri)
        assertFalse(WhatsappHelper.isPlaceholder("919876543210"))
        assertEquals("https", uri!!.scheme)
        assertEquals("wa.me", uri.host)
        assertTrue(uri.toString().startsWith("https://wa.me/919876543210?text="))
    }

    @Test
    fun endToEndJourney_welcomeLanguageValidationNavigationAndEnquirySubmission() {
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("continue_button").fetchSemanticsNodes().isNotEmpty()
        }

        // 1. Test language switching to Marathi and back to English
        composeRule.onNodeWithTag("language_pill_mr").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("पुढे चला").assertIsDisplayed()

        composeRule.onNodeWithTag("language_pill_en").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Continue to AgroSathi").assertIsDisplayed()

        // 2. Test empty/invalid validation on Welcome Screen
        composeRule.onNodeWithTag("continue_button").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Please enter your full name.").assertIsDisplayed()

        // 3. Enter valid farmer details and proceed to Dashboard
        composeRule.onNodeWithTag("farmer_name_input").performScrollTo().performTextInput("Rajesh Deshmukh")
        composeRule.onNodeWithTag("farmer_mobile_input").performScrollTo().performTextInput("9876543210")
        composeRule.onNodeWithTag("continue_button").performScrollTo().performClick()

        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("dashboard_greeting").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("dashboard_greeting").assertIsDisplayed()
        composeRule.onNodeWithTag("stat_total_products").assertIsDisplayed()

        // 4. Navigate to Crop & Product Assistant via bottom nav
        composeRule.onNodeWithTag("nav_assistant").performClick()
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("assistant_search_input").fetchSemanticsNodes().isNotEmpty()
        }

        // 5. Test empty search result handling & reset
        composeRule.onNodeWithTag("assistant_search_input").performTextInput("zzzz_nonexistent_product")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("empty_search_card").assertIsDisplayed()
        composeRule.onNodeWithTag("reset_filters_button").performClick()
        composeRule.waitForIdle()

        // 6. Filter by Cotton crop and add a product to enquiry cart
        composeRule.onNodeWithTag("crop_chip_cotton").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("add_btn_seed_cotton_bg2").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("enquiry_cart_bar").assertIsDisplayed()

        // 7. Open Enquiry Submit Sheet and save locally
        composeRule.onNodeWithTag("review_submit_enquiry_btn").performClick()
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("submit_enquiry_button").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("enquiry_notes_input").performTextInput("Gaigaon Test Plot")
        composeRule.onNodeWithTag("submit_enquiry_button").performClick()

        // 8. Navigate to Reports from confirmation dialog and verify Room persistence
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("confirm_view_reports_btn").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("confirm_view_reports_btn").performClick()

        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("reports_total_enquiries").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Gaigaon Test Plot").assertIsDisplayed()

        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = AgroDatabase.getInstance(context)
        assertNotNull(db)
    }
}
