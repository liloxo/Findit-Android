package com.app.findit.features.browse.domain

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Listing(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val type: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val city: String = "",
    val area: String? = null,
    val dateTime: Timestamp? = null,
    val transportType: String? = null,
    val tags: List<String> = emptyList(),
    val photoUris: List<String> = emptyList(),
    val contact: String = "",
    val status: String = "",
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun getListingType(): ListingType {
        return try {
            ListingType.valueOf(type)
        } catch (e: Exception) {
            ListingType.LOST
        }
    }
    
    fun getListingStatus(): ListingStatus {
        return try {
            ListingStatus.valueOf(status)
        } catch (e: Exception) {
            ListingStatus.ACTIVE
        }
    }
}

