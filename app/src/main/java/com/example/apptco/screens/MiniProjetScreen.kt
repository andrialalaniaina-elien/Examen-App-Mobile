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
fun MiniProjetScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Hérité de HomeScreen
        }
    }

    // Liste des équipes et projets structurée de manière propre
    val projets = listOf(
        ProjetData(
            teamName = "The Packets Watchers",
            subject = "Simulateur d'attaques Réseau et Détection Intelligente",
            membersCount = 6
        ),
        ProjetData(
            teamName = "SecureLink",
            subject = "Messagerie Instantanée Sécurisée en Réseau Local",
            membersCount = 5
        ),
        ProjetData(
            teamName = "Radius Rangers",
            subject = "Portail Captif Wi-Fi et Gestion des Accès (Hotspot)",
            membersCount = 6
        ),
        ProjetData(
            teamName = "The Pingers",
            subject = "Tableau de Bord de Supervision Réseau (Monitoring Tool)",
            membersCount = 6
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
                        text = "🏆 Concours Mini-Projets",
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

                // 👨‍🏫 CARTE DU JURY & LIEU
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "📋 Informations Générales")
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "📍 Lieu d'évaluation", color = TextSecondary, fontSize = 14.sp)
                            Text(text = "Vitrine numérique", color = TextDark, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = LightBackground)

                        Text(text = "👨‍🏫 Membres du Jury :", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val jurys = listOf("Dr. Shine", "Dr. Mika", "Pr. Manda")
                            jurys.forEach { jury ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(AccentBlueLight, shape = RoundedCornerShape(10.dp))
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = jury, color = DeepBlue, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }

                // 🚀 SECTION PROJETS CANDIDATS
                SportSectionHeader(title = "🚀 Projets en Compétition")

                // Affichage des cartes projets
                projets.forEach { projet ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            // Ligne supérieure : Nom équipe (Badge discret) et effectif (À droite)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(LightBackground, shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "👥 ${projet.teamName}",
                                        color = TextDark,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Text(
                                    text = "${projet.membersCount} membres",
                                    color = TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Titre ou sujet du projet
                            Text(
                                text = projet.subject,
                                color = TextDark,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 22.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// Classe de données pour structurer proprement chaque projet
data class ProjetData(
    val teamName: String,
    val subject: String,
    val membersCount: Int
)