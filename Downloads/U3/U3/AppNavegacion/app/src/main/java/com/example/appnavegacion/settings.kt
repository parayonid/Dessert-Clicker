package com.example.appnavegacion

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.navigation.NavController

@Composable
fun SettingsScreen(navController: NavController) {
    Column {
        Text("Pantalla Settings")

        Button(onClick = {
            navController.navigate("home")
        }) {
            Text("Volver a Home")
        }
    }
}