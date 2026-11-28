package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.FarmerProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.agroDataStore: DataStore<Preferences> by preferencesDataStore(name = "agrosathi_prefs")

class FarmerPreferences(private val context: Context) {

    companion object {
        const val PLACEHOLDER_WHATSAPP_NUMBER = "91XXXXXXXXXX"

        private val KEY_FARMER_NAME = stringPreferencesKey("farmer_name")
        private val KEY_FARMER_MOBILE = stringPreferencesKey("farmer_mobile")
        private val KEY_LANGUAGE = stringPreferencesKey("app_language")
        private val KEY_ONBOARDED = booleanPreferencesKey("is_onboarded")
        private val KEY_WHATSAPP_NUMBER = stringPreferencesKey("agency_whatsapp_number")
        private val KEY_SAMPLE_SEEDED = booleanPreferencesKey("sample_enquiries_seeded")
    }

    val farmerProfileFlow: Flow<FarmerProfile> = context.agroDataStore.data.map { prefs ->
        FarmerProfile(
            name = prefs[KEY_FARMER_NAME].orEmpty(),
            mobileNumber = prefs[KEY_FARMER_MOBILE].orEmpty(),
            language = AppLanguage.fromCode(prefs[KEY_LANGUAGE]),
            isOnboarded = prefs[KEY_ONBOARDED] ?: false
        )
    }

    val whatsappNumberFlow: Flow<String> = context.agroDataStore.data.map { prefs ->
        prefs[KEY_WHATSAPP_NUMBER].orEmpty().ifBlank { PLACEHOLDER_WHATSAPP_NUMBER }
    }

    val hasSeededSamplesFlow: Flow<Boolean> = context.agroDataStore.data.map { prefs ->
        prefs[KEY_SAMPLE_SEEDED] ?: false
    }

    suspend fun saveFarmerProfile(name: String, mobile: String, language: AppLanguage) {
        context.agroDataStore.edit { prefs ->
            prefs[KEY_FARMER_NAME] = name.trim()
            prefs[KEY_FARMER_MOBILE] = mobile.trim()
            prefs[KEY_LANGUAGE] = language.code
            prefs[KEY_ONBOARDED] = true
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.agroDataStore.edit { prefs ->
            prefs[KEY_LANGUAGE] = language.code
        }
    }

    suspend fun saveWhatsappNumber(tenDigitNumber: String) {
        context.agroDataStore.edit { prefs ->
            val sanitized = tenDigitNumber.filter { it.isDigit() }
            prefs[KEY_WHATSAPP_NUMBER] = if (sanitized.length == 10) "91$sanitized" else PLACEHOLDER_WHATSAPP_NUMBER
        }
    }

    suspend fun resetWhatsappPlaceholder() {
        context.agroDataStore.edit { prefs ->
            prefs[KEY_WHATSAPP_NUMBER] = PLACEHOLDER_WHATSAPP_NUMBER
        }
    }

    suspend fun markSamplesSeeded() {
        context.agroDataStore.edit { prefs ->
            prefs[KEY_SAMPLE_SEEDED] = true
        }
    }
}
