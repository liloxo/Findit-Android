package com.app.findit.features.listing_details.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.app.findit.features.browse.domain.Categories
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.domain.ListingStatus
import com.app.findit.features.listing_details.logic.EditListingViewModel
import com.app.findit.features.listing_details.widgets.DeleteConfirmationDialog
import com.app.findit.features.listing_details.widgets.SectionTitle
import com.app.findit.features.listing_details.widgets.StatusSelector
import com.app.findit.features.listing_details.widgets.TypeBadge

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun EditListingScreen(
    listing: Listing,
    navController: NavController,
    onListingUpdated: (Listing) -> Unit = {},
    onListingDeleted: (String) -> Unit = {},
    viewModel: EditListingViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    var title by remember { mutableStateOf(listing.title) }
    var description by remember { mutableStateOf(listing.description) }
    var selectedCategory by remember { mutableStateOf(listing.category) }
    var city by remember { mutableStateOf(listing.city) }
    var area by remember { mutableStateOf(listing.area ?: "") }
    var transportType by remember { mutableStateOf(listing.transportType ?: "") }
    var contact by remember { mutableStateOf(listing.contact) }
    var selectedStatus by remember { mutableStateOf(listing.getListingStatus()) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Listing") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = MaterialTheme.colorScheme.error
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
        ) {
            // Image Section - Disabled for now (Firebase Storage requires Blaze plan)
            /*
            if (listing.photoUris.isNotEmpty()) {
                Box {
                    AsyncImage(
                        model = listing.photoUris.first(),
                        contentDescription = listing.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    OutlinedButton(
                        onClick = { /* TODO: Image picker */ },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add Image")
                    }
                }
            }
            */
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Form Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TypeBadge(listingType = listing.getListingType())
                
                // Title
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    maxLines = 6
                )
                
                // Category
                SectionTitle(text = "Category")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Categories.all.forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category) }
                        )
                    }
                }
                
                // City
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                // Area
                OutlinedTextField(
                    value = area,
                    onValueChange = { area = it },
                    label = { Text("Area (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                // Transport Type
                OutlinedTextField(
                    value = transportType,
                    onValueChange = { transportType = it },
                    label = { Text("Transport Type (Optional)") },
                    placeholder = { Text("e.g., Taxi, Bus, Train") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                // Contact
                OutlinedTextField(
                    value = contact,
                    onValueChange = { contact = it },
                    label = { Text("Contact") },
                    placeholder = { Text("Email or Phone") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                // Status
                StatusSelector(
                    selectedStatus = selectedStatus,
                    onStatusSelected = { selectedStatus = it }
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Save Button
                Button(
                    onClick = {
                        val updatedListing = listing.copy(
                            title = title,
                            description = description,
                            category = selectedCategory,
                            city = city,
                            area = area.ifEmpty { null },
                            transportType = transportType.ifEmpty { null },
                            contact = contact,
                            status = selectedStatus.name
                        )
                        viewModel.updateListing(updatedListing) {
                            onListingUpdated(updatedListing)
                            navController.navigateUp()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !state.isLoading
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White
                        )
                    } else {
                        Text("Save Changes")
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
    
    // Delete Confirmation Dialog
    if (showDeleteDialog) {
        DeleteConfirmationDialog(
            onDismiss = { showDeleteDialog = false },
            onConfirm = {
                showDeleteDialog = false
                viewModel.deleteListing(listing.id) {
                    onListingDeleted(listing.id)
                    navController.navigateUp()
                }
            }
        )
    }
}

