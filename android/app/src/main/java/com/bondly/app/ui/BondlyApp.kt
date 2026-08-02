package com.bondly.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bondly.app.feature.home.HomeScreen
import com.bondly.app.feature.onboarding.OnboardingScreen

@Composable
fun BondlyApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "onboarding") {
        composable("onboarding") {
            OnboardingScreen(onCardCreated = { navController.navigate("home") })
        }
        composable("home") {
            HomeScreen(onCreateMemory = { /* Photo Picker belongs here in the next slice. */ })
        }
    }
}
