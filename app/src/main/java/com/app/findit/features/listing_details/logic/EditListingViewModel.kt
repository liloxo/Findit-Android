package com.app.findit.features.listing_details.logic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.findit.features.browse.data.ListingRepository
import com.app.findit.features.browse.domain.Listing
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EditListingViewModel(
    private val repository: ListingRepository = ListingRepository()
) : ViewModel() {
    
    private val _state = MutableStateFlow(EditListingState())
    val state: StateFlow<EditListingState> = _state.asStateFlow()
    
    fun updateListing(listing: Listing, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.updateListing(listing)
                .onSuccess {
                    _state.value = _state.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to update listing"
                    )
                }
        }
    }
    
    fun deleteListing(listingId: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.deleteListing(listingId)
                .onSuccess {
                    _state.value = _state.value.copy(isLoading = false)
                    onSuccess()
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to delete listing"
                    )
                }
        }
    }
}

data class EditListingState(
    val isLoading: Boolean = false,
    val error: String? = null
)

