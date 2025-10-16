package com.app.findit.features.profile.logic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.findit.core.auth.AuthManager
import com.app.findit.features.browse.data.ListingRepository
import com.app.findit.features.browse.domain.Listing
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: ListingRepository = ListingRepository(),
    private val authManager: AuthManager = AuthManager()
) : ViewModel() {
    
    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state.asStateFlow()
    
    private val userListingsMutable = mutableListOf<Listing>()
    
    init {
        loadUserListings()
    }
    
    fun loadUserListings() {
        val userId = authManager.currentUserId
        
        if (userId == null) {
            _state.value = _state.value.copy(
                error = "User not signed in",
                isLoading = false
            )
            return
        }
        
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.getListingsByUserId(userId)
                .onSuccess { listings ->
                    userListingsMutable.clear()
                    userListingsMutable.addAll(listings)
                    _state.value = _state.value.copy(
                        userListings = userListingsMutable.toList(),
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to load your listings"
                    )
                }
        }
    }
    
    fun retry() {
        loadUserListings()
    }
    
    fun updateListingLocally(updatedListing: Listing) {
        val index = userListingsMutable.indexOfFirst { it.id == updatedListing.id }
        if (index != -1) {
            userListingsMutable[index] = updatedListing
            _state.value = _state.value.copy(userListings = userListingsMutable.toList())
        }
    }
    
    fun removeListingLocally(listingId: String) {
        userListingsMutable.removeIf { it.id == listingId }
        _state.value = _state.value.copy(userListings = userListingsMutable.toList())
    }
}

