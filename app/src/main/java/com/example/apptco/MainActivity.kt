package com.example.apptco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.*
import com.example.apptco.screens.*
import com.example.apptco.ui.theme.AppTCOTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTCOTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {

                    composable("home") {
                        HomeScreen(navController)
                    }

                    composable("sport") {
                        SportScreen(navController)
                    }

                    composable("basket") {
                        BasketScreen()
                    }

                    composable("football") {
                        FootballScreen()
                    }

                    composable("excursion") {
                        ExcursionScreen()
                    }

                    composable("semaine_telecom") {
                        SemaineTelecommunicationScreen()
                    }

                    composable("pedagogique") {
                        PedagogiqueScreen()
                    }
                }
            }
        }
    }
}