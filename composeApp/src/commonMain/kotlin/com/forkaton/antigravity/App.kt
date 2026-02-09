package com.forkaton.antigravity

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
// HAPUS @Preview di sini
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Requirement 1: Nama
            Text(text = "Halo, Anselmus Herpin Hasugian!")

            // Requirement 2: NIM
            Text(text = "NIM: 123140020")

            // Requirement 3: Platform
            // Jika getPlatform() masih merah, ganti baris ini jadi:
            // Text(text = "Running on: Android/Desktop")
            Text(text = "Running on: ${getPlatform().name}")
        }
    }
}