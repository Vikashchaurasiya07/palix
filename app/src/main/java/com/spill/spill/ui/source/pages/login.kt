package com.spill.spill.ui.source.pages

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Login(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Hello")

        Spacer(modifier = Modifier.height(20.dp))

        ExportLogoButton()
    }
}

@Composable
fun ExportLogoButton() {

    val context = LocalContext.current

    Button(
        onClick = {

            val saved = exportSpillLogo(context)

            android.widget.Toast.makeText(
                context,
                if (saved)
                    "SPILL logo saved to Pictures/Spill!"
                else
                    "Failed to save logo",
                android.widget.Toast.LENGTH_LONG
            ).show()
        }
    ) {
        Text("Export Spill Logo")
    }
}
