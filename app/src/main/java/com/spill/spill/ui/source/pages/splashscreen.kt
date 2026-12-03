package com.spill.spill.ui.source.pages

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun Splashscreen(navController: NavController) {

    val colors = MaterialTheme.colorScheme

    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        // Start fade-in
        visible = true

        // Wait for fade-in animation and splash duration
        delay(700)

        // Fade-out
        visible = false

        delay(300)

        // Navigate to onboarding
        navController.navigate("onboardingscreen") {
            popUpTo("Splashscreen") {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background),
        contentAlignment = Alignment.Center
    ) {

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(
                animationSpec = tween(
                    durationMillis = 700
                )
            ),
            exit = fadeOut(
                animationSpec = tween(
                    durationMillis = 600
                )
            )
        ) {
            Spill(
                modifier = Modifier.size(300.dp)
            )
        }
    }
}
