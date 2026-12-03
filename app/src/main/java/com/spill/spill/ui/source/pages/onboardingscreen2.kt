package com.spill.spill.ui.source.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.spill.spill.R


@Composable
fun OnboardingScreen2(navController: NavController){
    val  image = painterResource(R.drawable.onboardingscreen2)


    Box(modifier = Modifier
        .fillMaxSize()
    ){
        Image(
            painter = image,
            contentDescription = null
        )


    }

}