package com.atnzvdev.presentation.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.atnzvdev.presentation.ui.Main.MainScreen
import com.atnzvdev.presentation.ui.components.MainBottomNavigationBar
import com.atnzvdev.presentation.ui.navigation.CompasRoute
import com.atnzvdev.presentation.ui.navigation.HomeRoute
import com.atnzvdev.presentation.ui.navigation.LibraryRoute
import com.atnzvdev.presentation.ui.navigation.MainGraph
import com.atnzvdev.presentation.ui.navigation.ProfileRoute
import com.atnzvdev.presentation.ui.navigation.StudyRoute
import com.atnzvdev.presentation.ui.theme.NamazhanaTheme

@Composable
fun MainFlow() {
    NamazhanaTheme {
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        val showBottomBar = currentDestination?.let { dest ->
            dest.hasRoute<HomeRoute>() ||
                    dest.hasRoute<LibraryRoute>() ||
                    dest.hasRoute<StudyRoute>() ||
                    dest.hasRoute<CompasRoute>() ||
                    dest.hasRoute<ProfileRoute>()
        } ?: false
        Scaffold(
            bottomBar = {
                AnimatedVisibility(showBottomBar) {
                    MainBottomNavigationBar(navController, currentDestination)
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = MainGraph,
                modifier = Modifier.padding(innerPadding)
            ) {

                navigation<MainGraph>(startDestination = HomeRoute) {
                    composable<HomeRoute> { MainScreen() }
//                    composable<CompasRoute> { MainScreen() }
//                    composable<LibraryRoute> { MainScreen() }
//                    composable<StudyRoute> { BookmarkScreen() }
//                    composable<ProfileRoute> {
//                        ProfileScreen(onNavigationBack = { navController.popBackStack() })
//                    }
                }
            }
        }
    }
}