package com.fic.mobile_app_base_compose.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFE1F5FE) // cambio visual 1 (color fondo)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Hola",
                fontSize = 30.sp, // cambio visual 2 (tamaño)
                color = Color(0xFF01579B)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Bienvenido a la app"
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { }) {
                Text("Continuar")
            }
        }
    }
}