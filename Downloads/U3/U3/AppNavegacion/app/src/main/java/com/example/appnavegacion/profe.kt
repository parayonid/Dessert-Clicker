package com.example.appnavegacion

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.navigation.NavController
@Composable
fun ProfeScreen(navController: NavController) {
    Column {
        Text("Pantalla Profe")

        Button(onClick = {
            navController.navigate("home")
        }) {
            Text("Volver")
        }
    }
}