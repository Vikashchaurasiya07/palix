
package com.spill.spill.ui.source.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun SignUp(navController: NavController) {

    val colors = MaterialTheme.colorScheme

    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }

    var selectedDate by remember { mutableStateOf<Long?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }

    val dateFormatter = remember {
        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    }

    // Calculate age
    val isAdult = selectedDate?.let { dob ->

        val today = Calendar.getInstance()

        val birthDate = Calendar.getInstance().apply {
            timeInMillis = dob
        }

        var age = today.get(Calendar.YEAR) -
                birthDate.get(Calendar.YEAR)

        if (
            today.get(Calendar.DAY_OF_YEAR) <
            birthDate.get(Calendar.DAY_OF_YEAR)
        ) {
            age--
        }

        age >= 18

    } ?: false

    val isValid = firstname.isNotBlank() &&
            lastname.isNotBlank() &&
            selectedDate != null &&
            isAdult

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(50.dp))

        Text(
            text = "Create a new account",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.primary
        )

        Spacer(modifier = Modifier.height(40.dp))

        // First Name
        OutlinedTextField(
            value = firstname,
            onValueChange = { firstname = it },
            label = { Text("First Name") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Last Name
        OutlinedTextField(
            value = lastname,
            onValueChange = { lastname = it },
            label = { Text("Last Name") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Date of Birth
        OutlinedTextField(
            value = selectedDate?.let {
                dateFormatter.format(Date(it))
            } ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text("Date of Birth") },
            placeholder = { Text("DD/MM/YYYY") },

            trailingIcon = {
                IconButton(
                    onClick = {
                        showDatePicker = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "Change Date of Birth",
                        tint = colors.primary
                    )
                }
            },

            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            isError = selectedDate != null && !isAdult
        )

        // Age validation
        if (selectedDate != null && !isAdult) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "You must be at least 18 years old to sign up.",
                color = colors.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        // Sign Up Button
        Button(
            onClick = {
                if (isValid) {
                    navController.navigate("nextScreen")
                }
            },
            enabled = isValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Sign Up",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }

    // Date Picker Dialog
    if (showDatePicker) {

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate,
            yearRange = 1900..Calendar.getInstance().get(Calendar.YEAR)
        )

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        selectedDate =
                            datePickerState.selectedDateMillis

                        showDatePicker = false
                    }
                ) {
                    Text("Confirm")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Cancel")
                }
            }

        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
        }
    }
}
