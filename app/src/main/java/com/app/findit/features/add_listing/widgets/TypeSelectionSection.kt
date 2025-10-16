package com.app.findit.features.add_listing.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.app.findit.core.theme.AppTheme
import com.app.findit.features.browse.domain.ListingType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TypeSelectionSection(
    selectedType: ListingType?,
    onTypeSelected: (ListingType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Type:",
            style = AppTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
        )
        
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier.weight(1f)
        ) {
            SegmentedButton(
                selected = selectedType == ListingType.LOST,
                onClick = { onTypeSelected(ListingType.LOST) },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
            ) {
                Text("Lost Item")
            }
            
            SegmentedButton(
                selected = selectedType == ListingType.FOUND,
                onClick = { onTypeSelected(ListingType.FOUND) },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
            ) {
                Text("Found Item")
            }
        }
    }
}

