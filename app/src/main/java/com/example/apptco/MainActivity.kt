package com.example.apptco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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

                    // ===== Accueil =====
                    composable("home") {
                        HomeScreen(navController)
                    }

                    // ===== Sports =====
                    composable("sport") {
                        SportScreen(navController)
                    }

                    composable("basket") {
                        BasketScreen()
                    }

                    composable("football") {
                        FootballScreen()
                    }

                    // ===== Excursion =====
                    composable("excursion") {
                        ExcursionScreen()
                    }

                    // ===== Semaine Télécom =====
                    composable("semaine_telecom") {
                        SemaineTelecommunicationScreen(navController)
                    }

                    // ===== Activités pédagogiques =====
                    composable("pedagogique") {
                        PedagogiqueScreen()
                    }

                    // ===== Jour 1 =====
                    composable("conference") {
                        ConferenceScreen()
                    }

                    // ===== Jour 2 =====
                    composable("miniprojet") {
                        MiniProjetScreen()
                    }

                    // ===== Jour 4 =====
                    composable("reception") {
                        ReceptionScreen()
                    }
                }
            }
        }
    }
}