package com.spill.spill.ui.source.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.spill.spill.R



@Composable
fun OnboardingScreen2(navController: NavController){
    val  image = painterResource(R.drawable.onboardingscreen2)
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background (colors.background)
            .systemBarsPadding()
            .padding(top = 24.dp)
            .padding( horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Got something to spill ?\uD83D\uDC40",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.primary
        )

        Spacer(modifier = Modifier.weight(0.4f))

        Box(modifier = Modifier
            .fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ){
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                painter = image,
                contentDescription = null
            )


        }

        Spacer(modifier = Modifier.weight(0.4f))

        Text(
            text = "Share confessions,workplace drama and everything in between",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = colors.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(0.4f))


        Button(
            onClick = {
                navController.navigate("OnboardingScreen")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Next")
        }

// Skip Button
        TextButton(
            onClick = {
                navController.navigate("login")
            }
        ) {
            Text("Skip")
        }


    }

}