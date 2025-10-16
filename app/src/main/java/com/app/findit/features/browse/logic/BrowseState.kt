package com.app.findit.features.browse.logic

import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.domain.ListingType

data class BrowseState(
    val listings: List<Listing> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedType: ListingType? = null,
    val selectedCity: String? = null,
    val selectedCategory: String? = null
)

