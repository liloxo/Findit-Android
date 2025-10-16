package com.app.findit

import androidx.compose.runtime.Composable
import com.app.findit.core.navigation.AppNavigation
import com.app.findit.core.theme.AppTheme

@Composable
fun app() {
    AppTheme {
        AppNavigation()
    }
}


