package com.app.findit.features.bottomnav.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.app.findit.core.navigation.Routes
import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.ui.BrowseScreen
import com.app.findit.features.profile.ui.ProfileScreen

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Browse : BottomNavItem(
        route = Routes.BROWSE,
        title = "Browse",
        icon = Icons.Default.Home
    )
    object Profile : BottomNavItem(
        route = Routes.PROFILE,
        title = "Profile",
        icon = Icons.Default.Person
    )
}

@Composable
fun BottomNavScreen(
    onNavigateToDetails: (Listing) -> Unit = {},
    onNavigateToEdit: (listing: Listing, onUpdate: (Listing) -> Unit, onDelete: (String) -> Unit) -> Unit = { _, _, _ -> },
    onNavigateToAddListing: () -> Unit = {}
) {
    val navController = rememberNavController()
    val navItems = listOf(
        BottomNavItem.Browse,
        BottomNavItem.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                navItems.forEach { item ->
                    NavigationBarItem(
                        icon = { 
                            Icon(
                                imageVector = item.icon, 
                                contentDescription = item.title,
                                modifier = Modifier.size(24.dp)
                            ) 
                        },
                        label = { Text(item.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddListing,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Create Post"
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.BROWSE,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.BROWSE) { 
                BrowseScreen(
                    onListingClick = { listing ->
                        onNavigateToDetails(listing)
                    }
                )
            }
            
            composable(Routes.PROFILE) { 
                ProfileScreen(
                    onListingClick = { listing, onUpdate, onDelete ->
                        onNavigateToEdit(listing, onUpdate, onDelete)
                    }
                )
            }
        }
    }
}
