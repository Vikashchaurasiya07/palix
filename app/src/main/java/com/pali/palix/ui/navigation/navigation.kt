package com.pali.palix.ui.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.pali.palix.ui.source.login
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import com.pali.palix.ui.source.pages.onboardingscreen


@Composable
fun PalixNavigation(navController: NavHostController){
   NavHost(navController = navController, startDestination = "onboardingscreen"){
       composable ("onboardingscreen"){onboardingscreen(navController)}
       composable("login"){login(navController)}
   }

}