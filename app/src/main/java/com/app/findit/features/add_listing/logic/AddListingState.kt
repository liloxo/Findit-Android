package com.app.findit.features.add_listing.logic

import com.app.findit.features.browse.domain.ListingType

data class AddListingState(
    val selectedType: ListingType? = null,
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val city: String = "",
    val area: String = "",
    val transportType: String = "",
    val contact: String = "",
    val photoUris: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
) {
    val isFormValid: Boolean
        get() = selectedType != null &&
                title.isNotBlank() &&
                description.isNotBlank() &&
                category.isNotBlank() &&
                city.isNotBlank() &&
                contact.isNotBlank()
}

