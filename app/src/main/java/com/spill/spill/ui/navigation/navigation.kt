package com.spill.spill.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.spill.spill.ui.source.pages.Dashboard
import com.spill.spill.ui.source.pages.Login
import com.spill.spill.ui.source.pages.OnboardingScreen
import com.spill.spill.ui.source.pages.OnboardingScreen2
import com.spill.spill.ui.source.pages.OnboardingScreen3
import com.spill.spill.ui.source.pages.SignUp
import com.spill.spill.ui.source.pages.Splashscreen

@Composable
fun PalixNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "Splashscreen") {
        composable("Splashscreen") { Splashscreen(navController) }
        composable("onboardingscreen") { OnboardingScreen(navController) }
        composable("onboardingscreen2"){ OnboardingScreen2(navController) }
        composable("onboardingscreen3"){ OnboardingScreen3(navController) }
        composable("SignUp"){ SignUp(navController) }
        composable("login") { Login(navController) }
        composable("Dashboard"){ Dashboard(navController) }
    }
}
