package com.app.findit.features.listing_details.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.findit.features.browse.domain.ListingStatus

@Composable
fun StatusSelector(
    selectedStatus: ListingStatus,
    onStatusSelected: (ListingStatus) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SectionTitle(text = "Status")
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedStatus == ListingStatus.ACTIVE,
                onClick = { onStatusSelected(ListingStatus.ACTIVE) },
                label = { Text("Active") }
            )
            FilterChip(
                selected = selectedStatus == ListingStatus.RESOLVED,
                onClick = { onStatusSelected(ListingStatus.RESOLVED) },
                label = { Text("Resolved") }
            )
            FilterChip(
                selected = selectedStatus == ListingStatus.CLOSED,
                onClick = { onStatusSelected(ListingStatus.CLOSED) },
                label = { Text("Closed") }
            )
        }
    }
}

