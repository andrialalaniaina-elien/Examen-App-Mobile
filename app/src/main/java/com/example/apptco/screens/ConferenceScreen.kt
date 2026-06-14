package com.example.apptco.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConferenceScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Hérité de HomeScreen
        }
    }

    // Liste des conférences restructurée et triée par ordre chronologique
    val conferences = listOf(
        ConferenceData(
            time = "08h30 - 09h30",
            speaker = "Docteur Martin",
            theme = "Immersion avec l'Intelligence Artificielle",
            room = "Amphi 2"
        ),
        ConferenceData(
            time = "10h30 - 11h30",
            speaker = "Docteur Benjamin",
            theme = "Introduction à l'utilisation de la Fibre Optique",
            room = "Amphi 2"
        ),
        ConferenceData(
            time = "13h30 - 14h30",
            speaker = "Professeur Laurent",
            theme = "Leadership en tant qu'Ingénieur",
            room = "Amphi 2"
        )
    )

    Scaffold(
        containerColor = LightBackground // Hérité de HomeScreen
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // --- HEADER AVEC DÉGRADÉ ARRONDI ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.verticalGradient(colors = listOf(DarkBlueVariant, DeepBlue)),
                        shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 36.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🎤 Conférence GET 2026",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // --- CORPS DE L'INTERFACE ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // 🌟 SECTION SPONSORS GOLD (Mise en valeur horizontale épurée)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "✨ Sponsors Gold")
                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val sponsors = listOf("YAS", "Telma", "Airtel")
                            sponsors.forEach { sponsor ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(LightBackground, shape = RoundedCornerShape(12.dp))
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = sponsor,
                                        color = TextDark,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // 📅 SECTION PROGRAMME
                SportSectionHeader(title = "⏳ Planning des Interventions")

                // Affichage dynamique des cartes de conférence
                conferences.forEach { conf ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            // Ligne du haut : Heure (Bleu mis en avant) et Salle (Gris discret)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = conf.time,
                                    color = DeepBlue,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Box(
                                    modifier = Modifier
                                        .background(AccentBlueLight, shape = RoundedCornerShape(6.dp))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = conf.room,
                                        color = DarkBlueVariant,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Thème de la conférence (Gros et sombre)
                            Text(
                                text = conf.theme,
                                color = TextDark,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 22.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Intervenant / Speaker
                            Text(
                                text = "👨‍🏫 Par ${conf.speaker}",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

// Classe de données pour structurer proprement chaque intervention
data class ConferenceData(
    val time: String,
    val speaker: String,
    val theme: String,
    val room: String
)