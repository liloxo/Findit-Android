package com.app.findit.features.profile.logic

import com.app.findit.features.browse.domain.Listing

data class ProfileState(
    val userListings: List<Listing> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

