package com.app.findit.features.browse.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.findit.features.browse.logic.BrowseViewModel
import com.app.findit.features.browse.ui.widgets.CompactListItem
import com.app.findit.features.browse.ui.widgets.ErrorWidget
import com.app.findit.features.browse.ui.widgets.FilterBottomSheet
import com.app.findit.features.browse.ui.widgets.LatestPostsSection
import com.app.findit.features.browse.ui.widgets.LoadingWidget
import com.app.findit.features.browse.ui.widgets.SearchBar

@Composable
fun BrowseScreen(
    viewModel: BrowseViewModel = viewModel(),
    onListingClick: (com.app.findit.features.browse.domain.Listing) -> Unit = {}
) {
    val state by viewModel.state.collectAsState()
    var showFilterSheet by remember { mutableStateOf(false) }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Search Bar
        item {
            SearchBar(
                searchQuery = state.searchQuery,
                onSearchQueryChange = { query ->
                    viewModel.searchListings(query)
                }
            )
        }
        
        // Latest Posts Section
        item {
            LatestPostsSection(
                onSortClick = { showFilterSheet = true }
            )
        }
        
        // Loading State
        if (state.isLoading) {
            item {
                LoadingWidget()
            }
        }
        
        // Error State
        state.error?.let { error ->
            item {
                ErrorWidget(
                    errorMessage = error,
                    onRetry = { viewModel.retry() }
                )
            }
        }
        
        // List Items
        if (!state.isLoading && state.error == null) {
            items(state.listings) { listing ->
                CompactListItem(
                    listing = listing,
                    onItemClick = { onListingClick(listing) }
                )
            }
        }
    }
    
    if (showFilterSheet) {
        FilterBottomSheet(
            selectedType = state.selectedType,
            selectedCity = state.selectedCity,
            selectedCategory = state.selectedCategory,
            onFilterApply = { type, city, category ->
                viewModel.applyFilters(type, city, category)
            },
            onDismiss = { showFilterSheet = false }
        )
    }
}



