package com.example.model

enum class AppLanguage(val code: String, val nativeLabel: String, val shortBadge: String) {
    ENGLISH("en", "English", "EN"),
    HINDI("hi", "हिन्दी", "हिं"),
    MARATHI("mr", "मराठी", "मर");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class CropType {
    ALL,
    COTTON,
    SOYBEAN,
    WHEAT,
    PIGEON_PEA;

    companion object {
        val selectableCrops: List<CropType> = listOf(COTTON, SOYBEAN, WHEAT, PIGEON_PEA)

        fun fromName(name: String?): CropType =
            entries.firstOrNull { it.name == name } ?: COTTON
    }
}

enum class ProductCategory {
    ALL,
    SEEDS,
    FERTILIZERS,
    PESTICIDES,
    INSECTICIDES;

    companion object {
        val mainCategories: List<ProductCategory> =
            listOf(SEEDS, FERTILIZERS, PESTICIDES, INSECTICIDES)
    }
}

enum class AvailabilityStatus {
    IN_STOCK,
    LIMITED_STOCK,
    ON_ORDER
}

enum class EnquiryStatus {
    PENDING,
    CONTACTED,
    COMPLETED;

    fun next(): EnquiryStatus = when (this) {
        PENDING -> CONTACTED
        CONTACTED -> COMPLETED
        COMPLETED -> PENDING
    }

    companion object {
        fun fromName(name: String?): EnquiryStatus =
            entries.firstOrNull { it.name == name } ?: PENDING
    }
}

data class LocalizedText(
    val en: String,
    val hi: String,
    val mr: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> en
        AppLanguage.HINDI -> hi
        AppLanguage.MARATHI -> mr
    }
}

data class AgroProduct(
    val id: String,
    val name: LocalizedText,
    val category: ProductCategory,
    val crops: List<CropType>,
    val shortDescription: LocalizedText,
    val generalUsageInfo: LocalizedText,
    val samplePriceInr: Int,
    val unitLabel: LocalizedText,
    val availability: AvailabilityStatus,
    val isCropProtection: Boolean = category == ProductCategory.PESTICIDES || category == ProductCategory.INSECTICIDES
)

data class EnquiryCartItem(
    val product: AgroProduct,
    val quantity: Int = 1
)

data class FarmerProfile(
    val name: String = "",
    val mobileNumber: String = "",
    val language: AppLanguage = AppLanguage.ENGLISH,
    val isOnboarded: Boolean = false
)
