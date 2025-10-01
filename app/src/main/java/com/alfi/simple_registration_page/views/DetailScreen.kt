package com.alfi.simple_registration_page.views

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun DetailScreen(nim: String, nama: String, email: String, navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Detail Data", fontSize = 24.sp)
        Spacer(Modifier.height(20.dp))

        Text("NIM: $nim", fontSize = 18.sp)
        Text("Nama: $nama", fontSize = 18.sp)
        Text("Email: $email", fontSize = 18.sp)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate("login") },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("KEMBALI")
        }
    }
}
