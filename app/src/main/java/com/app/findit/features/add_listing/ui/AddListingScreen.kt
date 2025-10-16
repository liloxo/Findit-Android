package com.app.findit.features.add_listing.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.app.findit.features.add_listing.logic.AddListingViewModel
import com.app.findit.features.add_listing.widgets.CategorySelector
import com.app.findit.features.add_listing.widgets.ListingFormFields
import com.app.findit.features.add_listing.widgets.SubmitButton
import com.app.findit.features.add_listing.widgets.TypeSelectionSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddListingScreen(
    navController: NavController,
    viewModel: AddListingViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    
    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            navController.navigateUp()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Listing") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TypeSelectionSection(
                selectedType = state.selectedType,
                onTypeSelected = viewModel::updateType
            )
            
            ListingFormFields(
                title = state.title,
                onTitleChange = viewModel::updateTitle,
                description = state.description,
                onDescriptionChange = viewModel::updateDescription,
                city = state.city,
                onCityChange = viewModel::updateCity,
                area = state.area,
                onAreaChange = viewModel::updateArea,
                transportType = state.transportType,
                onTransportTypeChange = viewModel::updateTransportType,
                contact = state.contact,
                onContactChange = viewModel::updateContact
            )
            
            CategorySelector(
                selectedCategory = state.category,
                onCategorySelected = viewModel::updateCategory
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            SubmitButton(
                onClick = viewModel::submitListing,
                isEnabled = state.isFormValid,
                isLoading = state.isLoading
            )
            
            // Error message
            state.error?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

