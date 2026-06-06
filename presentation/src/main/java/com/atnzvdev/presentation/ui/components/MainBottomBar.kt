package com.atnzvdev.presentation.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Book
import androidx.compose.material.icons.twotone.CompassCalibration
import androidx.compose.material.icons.twotone.Home
import androidx.compose.material.icons.twotone.Mosque
import androidx.compose.material.icons.twotone.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.atnzvdev.presentation.ui.navigation.CompasRoute
import com.atnzvdev.presentation.ui.navigation.HomeRoute
import com.atnzvdev.presentation.ui.navigation.LibraryRoute
import com.atnzvdev.presentation.ui.navigation.ProfileRoute
import com.atnzvdev.presentation.ui.navigation.StudyRoute

data class NavigationTab<T : Any>(
    val route: T,
    val routeClass: kotlin.reflect.KClass<T>,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

@Composable
fun MainBottomNavigationBar(
    navController: NavController, currentDestination: NavDestination?
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceVariant, tonalElevation = 8.dp
    ) {
        val items = remember {
            listOf(
                NavigationTab(HomeRoute, HomeRoute::class, Icons.TwoTone.Home, "Главная"),
                NavigationTab(StudyRoute, StudyRoute::class, Icons.TwoTone.Mosque, "Обучение"),
                NavigationTab(
                    CompasRoute, CompasRoute::class, Icons.TwoTone.CompassCalibration, "Компас"
                ),
                NavigationTab(LibraryRoute, LibraryRoute::class, Icons.TwoTone.Book, "Библиотека"),
                NavigationTab(ProfileRoute, ProfileRoute::class, Icons.TwoTone.Person, "Профиль")
            )
        }

        items.forEach { tab ->
            val isSelected = currentDestination?.hasRoute(tab.routeClass) == true

            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    if (!isSelected) {
                        navController.navigate(tab.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label) })
        }
    }
}