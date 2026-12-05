package com.spill.spill.ui.source.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController


@Composable
fun Login(navController: NavController) {

    val colors = MaterialTheme.colorScheme
    var email by remember {mutableStateOf("")}
    var password by remember {mutableStateOf("")}
    var passwordVisible by remember { mutableStateOf(false)}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "SPILL",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.primary,
            modifier = Modifier
                .offset(y= (-280).dp)
        )


        OutlinedTextField(
            value = email,
            label = {Text("Email",
                modifier = Modifier
                    .padding(start = 16.dp)
                )},
            onValueChange = { email = it},
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .offset(y=(-180).dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFF352536),
                focusedBorderColor = Color(0xFF352536),
                focusedTextColor = Color(0xFF352536),
                unfocusedTextColor = Color(0xFF352536),
                cursorColor = Color(0xFF352536),
                focusedLabelColor = Color(0xFF352536),
                unfocusedLabelColor = Color(0xFF352536)
            )
        )

        Spacer(modifier = Modifier.height(25.dp))


        OutlinedTextField(
            value = password,
            label = { Text(
                "Password",
                modifier = Modifier.padding(start = 16.dp)
            ) },
            onValueChange = { password = it },
            shape = RoundedCornerShape(16.dp),

            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),

            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Default.Visibility
                        else
                            Icons.Default.VisibilityOff,

                        contentDescription = if (passwordVisible)
                            "Hide password"
                        else
                            "Show password"
                    )
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .offset(y=(-180).dp),

            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFF352536),
                focusedBorderColor = Color(0xFF352536),
                focusedTextColor = Color(0xFF352536),
                unfocusedTextColor = Color(0xFF352536),
                cursorColor = Color(0xFF352536),
                focusedLabelColor = Color(0xFF352536),
                unfocusedLabelColor = Color(0xFF352536)
            )
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button (
            onClick ={
                navController.navigate("OnboardingScreen2")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp)
                .offset(y = (-180).dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primary
            )
        )

        {
            Text (
                text = "Log in",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

        }




    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview(){
    Login(navController = rememberNavController())
}


