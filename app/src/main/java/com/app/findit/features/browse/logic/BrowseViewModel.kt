package com.app.findit.features.browse.logic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.findit.features.browse.data.ListingRepository
import com.app.findit.features.browse.domain.ListingType
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class BrowseViewModel(
    private val repository: ListingRepository = ListingRepository()
) : ViewModel() {
    
    private val _state = MutableStateFlow(BrowseState())
    val state: StateFlow<BrowseState> = _state.asStateFlow()
    
    private val searchQueryFlow = MutableStateFlow("")
    
    init {
        loadListings()
        setupSearchDebounce()
    }
    
    private fun setupSearchDebounce() {
        searchQueryFlow
            .debounce(500)
            .distinctUntilChanged()
            .onEach { query ->
                performSearch(query)
            }
            .launchIn(viewModelScope)
    }
    
    fun loadListings() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.getAllListings()
                .onSuccess { listings ->
                    _state.value = _state.value.copy(
                        listings = listings,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to load listings"
                    )
                }
        }
    }
    
    fun searchListings(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        searchQueryFlow.value = query
    }
    
    private fun performSearch(query: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            // If search query is empty and no filters, load all
            if (query.isEmpty() && 
                _state.value.selectedType == null && 
                _state.value.selectedCity == null && 
                _state.value.selectedCategory == null) {
                loadListings()
                return@launch
            }
            
            // Get listings with current filters
            repository.getListingsWithFilters(
                type = _state.value.selectedType,
                city = _state.value.selectedCity,
                category = _state.value.selectedCategory
            )
                .onSuccess { listings ->
                    // Apply search on top of filters
                    val filteredListings = if (query.isNotEmpty()) {
                        listings.filter { 
                            it.title.contains(query, ignoreCase = true) || 
                            it.description.contains(query, ignoreCase = true) 
                        }
                    } else {
                        listings
                    }
                    
                    _state.value = _state.value.copy(
                        listings = filteredListings,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Search failed"
                    )
                }
        }
    }
    
    fun filterByType(type: ListingType) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.getListingsByType(type)
                .onSuccess { listings ->
                    _state.value = _state.value.copy(
                        listings = listings,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Filter failed"
                    )
                }
        }
    }
    
    fun filterByCity(city: String) {
        _state.value = _state.value.copy(selectedCity = city)
        
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.getListingsByCity(city)
                .onSuccess { listings ->
                    _state.value = _state.value.copy(
                        listings = listings,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Filter failed"
                    )
                }
        }
    }
    
    fun applyFilters(type: ListingType?, city: String?, category: String?) {
        _state.value = _state.value.copy(
            selectedType = type,
            selectedCity = city,
            selectedCategory = category
        )
        
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            repository.getListingsWithFilters(
                type = type,
                city = city,
                category = category
            )
                .onSuccess { listings ->
                    // Apply search filter on top of Firestore filters
                    val filteredListings = if (_state.value.searchQuery.isNotEmpty()) {
                        listings.filter { 
                            it.title.contains(_state.value.searchQuery, ignoreCase = true) || 
                            it.description.contains(_state.value.searchQuery, ignoreCase = true) 
                        }
                    } else {
                        listings
                    }
                    
                    _state.value = _state.value.copy(
                        listings = filteredListings,
                        isLoading = false
                    )
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = error.message ?: "Filter failed"
                    )
                }
        }
    }
    
    fun clearFilters() {
        _state.value = _state.value.copy(
            searchQuery = "",
            selectedType = null,
            selectedCity = null,
            selectedCategory = null
        )
        loadListings()
    }
    
    fun retry() {
        loadListings()
    }
}

