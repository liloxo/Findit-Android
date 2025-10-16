package com.app.findit.features.profile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.ui.widgets.CompactListItem
import com.app.findit.features.browse.ui.widgets.ErrorWidget
import com.app.findit.features.browse.ui.widgets.LoadingWidget
import com.app.findit.features.profile.logic.ProfileViewModel
import com.app.findit.features.profile.widgets.EmptyStateWidget
import com.app.findit.features.profile.widgets.ProfileHeader

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel = viewModel(),
    onListingClick: (listing: Listing, onUpdate: (Listing) -> Unit, onDelete: (String) -> Unit) -> Unit = { _, _, _ -> }
) {
    val state by viewModel.state.collectAsState()
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ProfileHeader()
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
        
        // Empty State
        if (!state.isLoading && state.error == null && state.userListings.isEmpty()) {
            item {
                EmptyStateWidget(
                    message = "No posts yet. Tap + to create your first post!"
                )
            }
        }
        
        // User's Listings
        if (!state.isLoading && state.error == null) {
            items(state.userListings) { listing ->
                CompactListItem(
                    listing = listing,
                    onItemClick = { 
                        onListingClick(
                            listing,
                            { updatedListing -> viewModel.updateListingLocally(updatedListing) },
                            { listingId -> viewModel.removeListingLocally(listingId) }
                        )
                    }
                )
            }
        }
    }
}
