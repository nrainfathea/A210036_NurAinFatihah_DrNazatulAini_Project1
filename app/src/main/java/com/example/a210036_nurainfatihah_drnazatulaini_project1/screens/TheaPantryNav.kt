package com.example.a210036_nurainfatihah_drnazatulaini_project1.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a210036_nurainfatihah_drnazatulaini_project1.ViewModel.PantryViewModel

@Composable
fun TheaPantryNav() {
    val navController = rememberNavController()
    val viewModel: PantryViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute != "login" && currentRoute != "register") {
                BottomNav(navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") {
                LoginScreen(navController = navController, viewModel = viewModel)
            }

            composable("register") {
                RegisterScreen(navController = navController, viewModel = viewModel)
            }

            composable("home") {
                TheaPantryHomeScreen(navController = navController, viewModel = viewModel)
            }

            composable("shopping") {
                ShoppingScreen(viewModel = viewModel)
            }

            composable("profile") {
                ProfileScreen(viewModel = viewModel, navController = navController)
            }

            composable(
                route = "pantry_detail/{pantryName}",
                arguments = listOf(navArgument("pantryName") { type = NavType.StringType })
            ) { backStackEntry ->
                val pantryName = backStackEntry.arguments?.getString("pantryName") ?: ""
                PantryDetailScreen(pantryName, navController, viewModel)
            }
        }
    }
}

@Composable
fun BottomNav(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(containerColor = MaterialTheme.colorScheme.surface, tonalElevation = 8.dp) {
        NavigationBarItem(
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") { popUpTo("home") { saveState = true }; launchSingleTop = true; restoreState = true } },
            icon = { Icon(Icons.Rounded.Home, null) }, label = { Text("Home") }
        )
        NavigationBarItem(
            selected = currentRoute == "shopping",
            onClick = { navController.navigate("shopping") { popUpTo("home") { saveState = true }; launchSingleTop = true; restoreState = true } },
            icon = { Icon(Icons.Rounded.ShoppingCart, null) }, label = { Text("Shopping") }
        )
        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = { navController.navigate("profile") { popUpTo("home") { saveState = true }; launchSingleTop = true; restoreState = true } },
            icon = { Icon(Icons.Rounded.Person, null) }, label = { Text("Profile") }
        )
    }
}