package com.example.appnavegacion
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.navigation.NavController
@Composable
fun LoginScreen(navController: NavController) {
    var user = remember { mutableStateOf("") }
    var pass = remember { mutableStateOf("") }

    Column {
        Text("Login")

        TextField(value = user.value, onValueChange = { user.value = it }, label = { Text("Usuario") })
        TextField(value = pass.value, onValueChange = { pass.value = it }, label = { Text("Contraseña") })

        Button(onClick = {
            if (user.value == "admin" && pass.value == "1234") {
                navController.navigate("home")
            }
        }) {
            Text("Ingresar")
        }
    }
}