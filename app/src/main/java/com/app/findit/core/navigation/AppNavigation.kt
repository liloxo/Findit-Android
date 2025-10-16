package com.app.findit.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.findit.features.add_listing.ui.AddListingScreen
import com.app.findit.features.bottomnav.ui.BottomNavScreen
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.listing_details.ui.EditListingScreen
import com.app.findit.features.listing_details.ui.ListingDetailsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var selectedListing by remember { mutableStateOf<Listing?>(null) }
    var onUpdateCallback by remember { mutableStateOf<((Listing) -> Unit)?>(null) }
    var onDeleteCallback by remember { mutableStateOf<((String) -> Unit)?>(null) }
    
    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            BottomNavScreen(
                onNavigateToDetails = { listing ->
                    selectedListing = listing
                    onUpdateCallback = null
                    onDeleteCallback = null
                    navController.navigate(Routes.LISTING_DETAILS)
                },
                onNavigateToEdit = { listing, onUpdate, onDelete ->
                    selectedListing = listing
                    onUpdateCallback = onUpdate
                    onDeleteCallback = onDelete
                    navController.navigate(Routes.EDIT_LISTING)
                },
                onNavigateToAddListing = {
                    navController.navigate(Routes.ADD_LISTING)
                }
            )
        }
        
        composable(Routes.LISTING_DETAILS) {
            selectedListing?.let { listing ->
                ListingDetailsScreen(
                    listing = listing,
                    navController = navController
                )
            }
        }
        
        composable(Routes.EDIT_LISTING) {
            selectedListing?.let { listing ->
                EditListingScreen(
                    listing = listing,
                    navController = navController,
                    onListingUpdated = { updatedListing ->
                        onUpdateCallback?.invoke(updatedListing)
                    },
                    onListingDeleted = { listingId ->
                        onDeleteCallback?.invoke(listingId)
                    }
                )
            }
        }
        
        composable(Routes.ADD_LISTING) {
            AddListingScreen(
                navController = navController
            )
        }
    }
}

