package com.whitecloud.SwitchWizard.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.whitecloud.SwitchWizard.presentation.converter.ConverterScreen

sealed class Screen(val route: String) {
    data object Converter : Screen("converter")
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Converter.route) {
        composable(Screen.Converter.route) {
            ConverterScreen()
        }
    }
}
