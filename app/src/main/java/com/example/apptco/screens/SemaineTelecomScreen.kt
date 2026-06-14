package com.example.apptco.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.clickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SemaineTelecommunicationScreen(navController: NavController) {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        androidx.compose.runtime.SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Reçu de HomeScreen
        }
    }

    // Modélisation des journées sous forme de données structurées
    val evenements = listOf(
        TelecomDayData(
            dayNumber = "J1",
            title = "Conférence",
            items = listOf(
                "🎤 Conférence avec les sponsors du GET",
                "🤝 Partenaires : YAS, entreprises télécoms",
                "📡 Thèmes : innovation, réseaux, télécoms"
            )
        ),
        TelecomDayData(
            dayNumber = "J2",
            title = "Mini-projets",
            items = listOf(
                "🎓 Présentation des mini-projets",
                "👨‍🏫 Devant le jury, professeurs et sponsors",
                "🏆 Évaluation et sélection des meilleurs projets"
            )
        ),
        TelecomDayData(
            dayNumber = "J3",
            title = "Sports & E-sport",
            items = listOf(
                "⚽ Finale Football à CNaPS Sport",
                "🏀 Finale Basketball à CNaPS Sport",
                "🎮 Tournoi E-sport : FIFA, PES, Ludo"
            )
        ),
        TelecomDayData(
            dayNumber = "J4",
            title = "Grande Réception",
            items = listOf(
                "🎉 Grande fête GET 2026",
                "🍽️ Réception officielle et animation",
                "🏆 Remise des prix et clôture de la semaine"
            )
        )
    )

    Scaffold(
        containerColor = LightBackground // Fond global hérité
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
                        text = "📡 Semaine Télécom 2026",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // --- CORPS DE LA TIMELINE ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                SportSectionHeader(title = "📅 Programme des activités")
                Spacer(modifier = Modifier.height(8.dp))

                evenements.forEachIndexed { index, item ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Indicateur de Jour à gauche (ex: J1, J2)
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(48.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(AccentBlueLight, shape = CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.dayNumber,
                                    color = DeepBlue,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Ligne verticale connectrice
                            if (index < evenements.lastIndex) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(130.dp) // Hauteur proportionnelle au bloc de texte
                                        .background(DeepBlue.copy(alpha = 0.2f))
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // Fiche de la journée (À Droite)
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .padding(bottom = 16.dp)
                                .clickable {

                                    when (item.title) {

                                        "Conférence" -> {
                                            navController.navigate("conference")
                                        }

                                        "Mini-projets" -> {
                                            navController.navigate("miniprojet")
                                        }

                                        "Grande Réception" -> {
                                            navController.navigate("reception")
                                        }
                                    }
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = CardWhite
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 1.dp
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                // Titre de l'activité du jour
                                Text(
                                    text = item.title,
                                    color = TextDark,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    color = LightBackground
                                )

                                // Liste des sous-activités de la journée
                                item.items.forEach { subItem ->
                                    Text(
                                        text = subItem,
                                        color = TextSecondary,
                                        fontSize = 13.5.sp,
                                        fontWeight = FontWeight.Normal,
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Classe de données simple pour encapsuler les informations de la semaine sans doublon
data class TelecomDayData(
    val dayNumber: String,
    val title: String,
    val items: List<String>
)