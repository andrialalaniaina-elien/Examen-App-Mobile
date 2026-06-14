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
fun ReceptionScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Hérité de HomeScreen
        }
    }

    // Chronologie complète et structurée de la réception
    val evenements = listOf(
        ReceptionEventData("08h00", "🍽️ Ouverture officielle", "Lancement de la Réception 2026"),
        ReceptionEventData("08h30", "🗣️ Prises de parole", "Discours officiels et protocolaires"),
        ReceptionEventData("09h30", "🎵 Animation culturelle", "Début de l'ambiance festive"),
        ReceptionEventData("10h00", "✨ Prestations par classe", "Shows et spectacles des étudiants"),
        ReceptionEventData("12h30", "🍽️ Déjeuner", "Grand repas partagé"),
        ReceptionEventData("13h30", "🤝 Cérémonie spéciale", "Accueil des 1ères années & Pot d'adieu des 5èmes années"),
        ReceptionEventData("14h00", "🏆 Remise des prix", "Récompenses et célébrations des vainqueurs"),
        ReceptionEventData("15h00", "📸 Photos souvenirs", "Séance shooting collective"),
        ReceptionEventData("16h00", "🎉 Animation non-stop", "Musique et danse jusqu'au soir"),
        ReceptionEventData("18h00", "🎊 Clôture officielle", "Fin de la semaine Télécom 2026")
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
                        text = "🎉 Grande Réception GET 2026",
                        color = Color.White,
                        fontSize = 22.sp,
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

                // 📍 CARTE LOGISTIQUE (Date & Lieu)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "📅 Infos pratiques")
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Date", color = TextSecondary, fontSize = 14.sp)
                            Text(text = "Vendredi 19 Juin 2026", color = TextDark, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = LightBackground)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Lieu", color = TextSecondary, fontSize = 14.sp)
                            Text(text = "Palacia Residence", color = DeepBlue, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // 🎶 TIMELINE DES PROGRAMMES
                SportSectionHeader(title = "🎶 Déroulement de la Journée")

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        evenements.forEachIndexed { index, event ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                // 1. L'Heure à gauche (Largeur fixe pour un alignement parfait)
                                Text(
                                    text = event.time,
                                    color = DeepBlue,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.width(55.dp)
                                )

                                // 2. L'indicateur graphique (Ligne + Rond)
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(horizontal = 10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .background(DeepBlue, shape = CircleShape)
                                            .padding(top = 4.dp)
                                    )
                                    if (index < evenements.lastIndex) {
                                        Box(
                                            modifier = Modifier
                                                .width(1.5.dp)
                                                .height(55.dp) // Relie élégamment chaque ligne
                                                .background(LightBackground)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(6.dp))

                                // 3. Le contenu de l'activité à droite
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = event.title,
                                        color = TextDark,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = event.description,
                                        color = TextSecondary,
                                        fontSize = 13.sp,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                            // Petit espace entre les blocs de la timeline
                            if (index < evenements.lastIndex) {
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// Structure de données locale pour nettoyer les chaînes répétitives
data class ReceptionEventData(
    val time: String,
    val title: String,
    val description: String
)