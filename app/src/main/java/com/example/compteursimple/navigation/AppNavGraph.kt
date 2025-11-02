package com.example.compteursimple.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.compteursimple.onboarding.OnboardingScreen
import com.example.compteursimple.home.HomeScreen
import com.example.compteursimple.about.AboutScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "onboarding") {
        composable("onboarding") {
            OnboardingScreen(onStartClick = { navController.navigate("home") })
        }
        composable("home") {
            HomeScreen(onAboutClick = { navController.navigate("about") })
        }
        composable("about") {
            AboutScreen(onBackClick = { navController.popBackStack() })
        }
    }
}