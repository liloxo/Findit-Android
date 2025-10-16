package com.app.findit.features.add_listing.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ListingFormFields(
    title: String,
    onTitleChange: (String) -> Unit,
    description: String,
    onDescriptionChange: (String) -> Unit,
    city: String,
    onCityChange: (String) -> Unit,
    area: String,
    onAreaChange: (String) -> Unit,
    transportType: String,
    onTransportTypeChange: (String) -> Unit,
    contact: String,
    onContactChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title
        OutlinedTextField(
            value = title,
            onValueChange = onTitleChange,
            label = { Text("Title") },
            placeholder = { Text("e.g., Black wallet lost in downtown") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        // Description
        OutlinedTextField(
            value = description,
            onValueChange = onDescriptionChange,
            label = { Text("Description") },
            placeholder = { Text("Provide detailed description...") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 6
        )
        
        // City
        OutlinedTextField(
            value = city,
            onValueChange = onCityChange,
            label = { Text("City") },
            placeholder = { Text("e.g., Dubai") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        // Area
        OutlinedTextField(
            value = area,
            onValueChange = onAreaChange,
            label = { Text("Area (Optional)") },
            placeholder = { Text("e.g., Dubai Marina") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        // Transport Type
        OutlinedTextField(
            value = transportType,
            onValueChange = onTransportTypeChange,
            label = { Text("Transport Type (Optional)") },
            placeholder = { Text("e.g., Taxi, Bus, Train") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        // Contact
        OutlinedTextField(
            value = contact,
            onValueChange = onContactChange,
            label = { Text("Contact") },
            placeholder = { Text("Email or Phone") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
    }
}

