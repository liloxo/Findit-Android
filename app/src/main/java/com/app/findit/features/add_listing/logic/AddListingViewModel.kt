package com.app.findit.features.add_listing.logic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.findit.core.auth.AuthManager
import com.app.findit.features.browse.data.ListingRepository
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.domain.ListingStatus
import com.app.findit.features.browse.domain.ListingType
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddListingViewModel(
    private val repository: ListingRepository = ListingRepository(),
    private val authManager: AuthManager = AuthManager()
) : ViewModel() {
    
    private val _state = MutableStateFlow(AddListingState())
    val state: StateFlow<AddListingState> = _state.asStateFlow()
    
    fun updateType(type: ListingType) {
        _state.value = _state.value.copy(selectedType = type)
    }
    
    fun updateTitle(title: String) {
        _state.value = _state.value.copy(title = title)
    }
    
    fun updateDescription(description: String) {
        _state.value = _state.value.copy(description = description)
    }
    
    fun updateCategory(category: String) {
        _state.value = _state.value.copy(category = category)
    }
    
    fun updateCity(city: String) {
        _state.value = _state.value.copy(city = city)
    }
    
    fun updateArea(area: String) {
        _state.value = _state.value.copy(area = area)
    }
    
    fun updateTransportType(transportType: String) {
        _state.value = _state.value.copy(transportType = transportType)
    }
    
    fun updateContact(contact: String) {
        _state.value = _state.value.copy(contact = contact)
    }
    
    fun addPhoto(uri: String) {
        _state.value = _state.value.copy(
            photoUris = _state.value.photoUris + uri
        )
    }
    
    fun removePhoto(uri: String) {
        _state.value = _state.value.copy(
            photoUris = _state.value.photoUris.filter { it != uri }
        )
    }
    
    fun submitListing() {
        val currentState = _state.value
        
        if (!currentState.isFormValid) {
            _state.value = currentState.copy(
                error = "Please fill in all required fields"
            )
            return
        }
        
        val userId = authManager.currentUserId
        if (userId == null) {
            _state.value = currentState.copy(
                error = "You must be logged in to post a listing"
            )
            return
        }
        
        viewModelScope.launch {
            _state.value = currentState.copy(isLoading = true, error = null)
            
            val listing = Listing(
                userId = userId,
                type = currentState.selectedType!!.name,
                title = currentState.title,
                description = currentState.description,
                category = currentState.category,
                city = currentState.city,
                area = currentState.area.ifEmpty { null },
                transportType = currentState.transportType.ifEmpty { null },
                contact = currentState.contact,
                photoUris = currentState.photoUris,
                status = ListingStatus.ACTIVE.name,
                createdAt = Timestamp.now(),
                updatedAt = Timestamp.now()
            )
            
            repository.createListing(listing)
                .onSuccess {
                    _state.value = currentState.copy(
                        isLoading = false,
                        isSuccess = true,
                        error = null
                    )
                }
                .onFailure { error ->
                    _state.value = currentState.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to create listing"
                    )
                }
        }
    }
    
    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
    
    fun resetForm() {
        _state.value = AddListingState()
    }
}

