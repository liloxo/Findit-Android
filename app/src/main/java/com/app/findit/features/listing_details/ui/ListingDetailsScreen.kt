package com.app.findit.features.listing_details.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.app.findit.core.theme.AppTheme
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.listing_details.widgets.ContactCard
import com.app.findit.features.listing_details.widgets.DetailRow
import com.app.findit.features.listing_details.widgets.LocationRow
import com.app.findit.features.listing_details.widgets.SectionTitle
import com.app.findit.features.listing_details.widgets.TypeBadge
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ListingDetailsScreen(
    listing: Listing,
    navController: NavController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listing Details") },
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
        ) {
            // Image Section
            if (listing.photoUris.isNotEmpty()) {
                AsyncImage(
                    model = listing.photoUris.first(),
                    contentDescription = listing.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No image available",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Content Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TypeBadge(listingType = listing.getListingType())
                
                // Title
                Text(
                    text = listing.title,
                    style = AppTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                
                LocationRow(
                    city = listing.city,
                    area = listing.area
                )

                HorizontalDivider()
                
                // Description Section
                SectionTitle(text = "Description")
                Text(
                    text = listing.description,
                    style = AppTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                HorizontalDivider()
                
                // Details Section
                SectionTitle(text = "Details")
                
                DetailRow(label = "Category", value = listing.category)
                
                listing.transportType?.let {
                    DetailRow(label = "Transport", value = it)
                }
                
                listing.dateTime?.let {
                    val dateFormat = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())
                    val dateString = dateFormat.format(it.toDate())
                    DetailRow(label = "Date & Time", value = dateString)
                }
                
                if (listing.tags.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    SectionTitle(text = "Tags")
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listing.tags.forEach { tag ->
                            AssistChip(
                                onClick = { },
                                label = { Text(tag) }
                            )
                        }
                    }
                }

                HorizontalDivider()
                
                // Contact Section
                SectionTitle(text = "Contact Information")
                
                ContactCard(contact = listing.contact)
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
