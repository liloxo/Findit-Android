package com.app.findit.features.listing_details.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.app.findit.core.theme.AppTheme
import com.app.findit.features.browse.domain.ListingType

@Composable
fun TypeBadge(
    listingType: ListingType,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(
                if (listingType == ListingType.LOST)
                    AppTheme.colors.lostStatus
                else
                    AppTheme.colors.foundStatus
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = if (listingType == ListingType.LOST) "Lost Item" else "Found Item",
            style = AppTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )
    }
}

