package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.EnquiryEntity
import com.example.data.local.FarmerPreferences
import com.example.data.repository.AgroRepository
import com.example.model.AgroProduct
import com.example.model.AppLanguage
import com.example.model.CropType
import com.example.model.EnquiryCartItem
import com.example.model.EnquiryStatus
import com.example.model.FarmerProfile
import com.example.model.ProductCategory
import com.example.util.WhatsappHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AgroUiState(
    val profile: FarmerProfile = FarmerProfile(),
    val isProfileLoaded: Boolean = false,
    val whatsappNumber: String = FarmerPreferences.PLACEHOLDER_WHATSAPP_NUMBER,
    val allProducts: List<AgroProduct> = emptyList(),
    val selectedCrop: CropType = CropType.ALL,
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val searchQuery: String = "",
    val filteredProducts: List<AgroProduct> = emptyList(),
    val enquiryCart: List<EnquiryCartItem> = emptyList(),
    val enquiries: List<EnquiryEntity> = emptyList(),
    val reportStatusFilter: EnquiryStatus? = null,
    val showWhatsappConfigDialog: Boolean = false,
    val pendingWhatsappMessage: String? = null
) {
    val totalCartItems: Int
        get() = enquiryCart.sumOf { it.quantity }

    val cartSampleTotalInr: Int
        get() = enquiryCart.sumOf { it.product.samplePriceInr * it.quantity }

    val isWhatsappPlaceholder: Boolean
        get() = WhatsappHelper.isPlaceholder(whatsappNumber)

    val filteredReports: List<EnquiryEntity>
        get() = if (reportStatusFilter == null) {
            enquiries
        } else {
            enquiries.filter { EnquiryStatus.fromName(it.status) == reportStatusFilter }
        }
}

private data class FilterState(
    val selectedCrop: CropType = CropType.ALL,
    val selectedCategory: ProductCategory = ProductCategory.ALL,
    val searchQuery: String = "",
    val enquiryCart: List<EnquiryCartItem> = emptyList(),
    val reportStatusFilter: EnquiryStatus? = null,
    val showWhatsappConfigDialog: Boolean = false,
    val pendingWhatsappMessage: String? = null
)

class AgroViewModel(
    private val repository: AgroRepository
) : ViewModel() {

    private val localState = MutableStateFlow(FilterState())
    private val isLoaded = MutableStateFlow(false)

    val uiState: StateFlow<AgroUiState> = combine(
        repository.farmerProfileFlow,
        repository.whatsappNumberFlow,
        repository.enquiriesFlow,
        localState,
        isLoaded
    ) { profile, whatsapp, enquiries, filters, loaded ->
        val filteredProducts = filterProducts(
            products = repository.products,
            crop = filters.selectedCrop,
            category = filters.selectedCategory,
            query = filters.searchQuery
        )
        AgroUiState(
            profile = profile,
            isProfileLoaded = loaded,
            whatsappNumber = whatsapp,
            allProducts = repository.products,
            selectedCrop = filters.selectedCrop,
            selectedCategory = filters.selectedCategory,
            searchQuery = filters.searchQuery,
            filteredProducts = filteredProducts,
            enquiryCart = filters.enquiryCart,
            enquiries = enquiries,
            reportStatusFilter = filters.reportStatusFilter,
            showWhatsappConfigDialog = filters.showWhatsappConfigDialog,
            pendingWhatsappMessage = filters.pendingWhatsappMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AgroUiState(allProducts = repository.products, filteredProducts = repository.products)
    )

    init {
        viewModelScope.launch {
            repository.ensureSampleEnquiriesSeeded()
            isLoaded.value = true
        }
    }

    private fun filterProducts(
        products: List<AgroProduct>,
        crop: CropType,
        category: ProductCategory,
        query: String
    ): List<AgroProduct> {
        val trimmed = query.trim().lowercase()
        return products.filter { product ->
            val matchesCrop = crop == CropType.ALL || product.crops.contains(crop)
            val matchesCategory = category == ProductCategory.ALL || product.category == category
            val matchesQuery = trimmed.isEmpty() ||
                product.name.en.lowercase().contains(trimmed) ||
                product.name.hi.lowercase().contains(trimmed) ||
                product.name.mr.lowercase().contains(trimmed) ||
                product.shortDescription.en.lowercase().contains(trimmed) ||
                product.shortDescription.hi.lowercase().contains(trimmed) ||
                product.shortDescription.mr.lowercase().contains(trimmed) ||
                product.category.name.lowercase().contains(trimmed) ||
                product.crops.any { it.name.lowercase().contains(trimmed) }
            matchesCrop && matchesCategory && matchesQuery
        }
    }

    fun selectLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.setLanguage(language)
        }
    }

    fun saveFarmerProfile(name: String, mobile: String, language: AppLanguage) {
        val normalizedMobile = WhatsappHelper.normalizeTenDigitMobile(mobile) ?: mobile.trim()
        viewModelScope.launch {
            repository.saveFarmerProfile(name, normalizedMobile, language)
        }
    }

    fun updateCropFilter(crop: CropType) {
        localState.update { it.copy(selectedCrop = crop) }
    }

    fun updateCategoryFilter(category: ProductCategory) {
        localState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun openAssistantWithCategory(category: ProductCategory) {
        localState.update {
            it.copy(selectedCategory = category, selectedCrop = CropType.ALL, searchQuery = "")
        }
    }

    fun openAssistantWithSearch(query: String) {
        localState.update {
            it.copy(searchQuery = query, selectedCategory = ProductCategory.ALL, selectedCrop = CropType.ALL)
        }
    }

    fun resetAssistantFilters() {
        localState.update {
            it.copy(selectedCrop = CropType.ALL, selectedCategory = ProductCategory.ALL, searchQuery = "")
        }
    }

    fun addToCart(product: AgroProduct) {
        localState.update { state ->
            val existing = state.enquiryCart.firstOrNull { it.product.id == product.id }
            val updated = if (existing == null) {
                state.enquiryCart + EnquiryCartItem(product = product, quantity = 1)
            } else {
                state.enquiryCart.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            }
            state.copy(enquiryCart = updated)
        }
    }

    fun decrementFromCart(productId: String) {
        localState.update { state ->
            val updated = state.enquiryCart.mapNotNull { item ->
                if (item.product.id != productId) {
                    item
                } else if (item.quantity > 1) {
                    item.copy(quantity = item.quantity - 1)
                } else {
                    null
                }
            }
            state.copy(enquiryCart = updated)
        }
    }

    fun removeFromCart(productId: String) {
        localState.update { state ->
            state.copy(enquiryCart = state.enquiryCart.filterNot { it.product.id == productId })
        }
    }

    fun submitEnquiry(
        farmerName: String,
        farmerMobile: String,
        selectedCrop: CropType,
        notes: String,
        onSaved: (String) -> Unit
    ) {
        val currentState = uiState.value
        val cart = currentState.enquiryCart
        if (cart.isEmpty()) return
        val normalizedMobile = WhatsappHelper.normalizeTenDigitMobile(farmerMobile) ?: farmerMobile.trim()
        val message = WhatsappHelper.buildCartEnquiryMessage(
            farmerName = farmerName.trim(),
            farmerMobile = normalizedMobile,
            crop = selectedCrop,
            cartItems = cart,
            notes = notes.trim(),
            language = currentState.profile.language
        )
        viewModelScope.launch {
            repository.submitEnquiry(
                farmerName = farmerName,
                farmerMobile = normalizedMobile,
                selectedCrop = selectedCrop,
                cartItems = cart,
                notes = notes,
                language = currentState.profile.language
            )
            localState.update { it.copy(enquiryCart = emptyList()) }
            onSaved(message)
        }
    }

    fun cycleEnquiryStatus(enquiry: EnquiryEntity) {
        val next = EnquiryStatus.fromName(enquiry.status).next()
        viewModelScope.launch {
            repository.updateEnquiryStatus(enquiry.id, next)
        }
    }

    fun deleteEnquiry(id: Long) {
        viewModelScope.launch {
            repository.deleteEnquiry(id)
        }
    }

    fun updateReportStatusFilter(status: EnquiryStatus?) {
        localState.update { it.copy(reportStatusFilter = status) }
    }

    fun openWhatsappConfigDialog(pendingMessage: String? = null) {
        localState.update {
            it.copy(showWhatsappConfigDialog = true, pendingWhatsappMessage = pendingMessage)
        }
    }

    fun dismissWhatsappConfigDialog() {
        localState.update {
            it.copy(showWhatsappConfigDialog = false, pendingWhatsappMessage = null)
        }
    }

    fun saveWhatsappNumber(tenDigitNumber: String) {
        viewModelScope.launch {
            repository.saveWhatsappNumber(tenDigitNumber)
        }
    }

    fun resetWhatsappPlaceholder() {
        viewModelScope.launch {
            repository.resetWhatsappPlaceholder()
        }
    }

    class Factory(private val repository: AgroRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AgroViewModel(repository) as T
        }
    }
}
