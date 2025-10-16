package com.app.findit.features.browse.ui.widgets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.findit.features.browse.domain.Categories
import com.app.findit.features.browse.domain.ListingType

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterBottomSheet(
    selectedType: ListingType?,
    selectedCity: String?,
    selectedCategory: String?,
    onFilterApply: (type: ListingType?, city: String?, category: String?) -> Unit,
    onDismiss: () -> Unit
) {
    var tempSelectedType by remember { mutableStateOf(selectedType) }
    var tempSelectedCity by remember { mutableStateOf(selectedCity ?: "") }
    var tempSelectedCategory by remember { mutableStateOf(selectedCategory) }
    
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Filter",
                    style = MaterialTheme.typography.headlineMedium
                )
                
                // Type Filter
                Text(
                    text = "Type",
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = tempSelectedType == null,
                        onClick = { tempSelectedType = null },
                        label = { Text("All") }
                    )
                    FilterChip(
                        selected = tempSelectedType == ListingType.LOST,
                        onClick = { tempSelectedType = ListingType.LOST },
                        label = { Text("Lost") }
                    )
                    FilterChip(
                        selected = tempSelectedType == ListingType.FOUND,
                        onClick = { tempSelectedType = ListingType.FOUND },
                        label = { Text("Found") }
                    )
                }
                
                HorizontalDivider()
                
                // City Filter
                Text(
                    text = "City",
                    style = MaterialTheme.typography.titleMedium
                )
                OutlinedTextField(
                    value = tempSelectedCity,
                    onValueChange = { tempSelectedCity = it },
                    label = { Text("Enter city") },
                    placeholder = { Text("e.g., Casablanca, Rabat...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                
                HorizontalDivider()
                
                // Category Filter
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.titleMedium
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Categories.all.forEach { category ->
                        FilterChip(
                            selected = tempSelectedCategory == category,
                            onClick = { 
                                tempSelectedCategory = if (tempSelectedCategory == category) null else category 
                            },
                            label = { Text(category) }
                        )
                    }
                }
            }
            
            // Action Buttons (Always visible at bottom)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        tempSelectedType = null
                        tempSelectedCity = ""
                        tempSelectedCategory = null
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear All")
                }
                
                Button(
                    onClick = {
                        onFilterApply(
                            tempSelectedType,
                            tempSelectedCity.ifEmpty { null },
                            tempSelectedCategory
                        )
                        onDismiss()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Apply")
                }
            }
        }
    }
}

