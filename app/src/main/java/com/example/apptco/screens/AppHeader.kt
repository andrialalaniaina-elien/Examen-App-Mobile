package com.example.apptco.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppHeader(title: String) {

    TopAppBar(
        title = {
            Text(text = "🎓 GET - $title")
        }
    )
}