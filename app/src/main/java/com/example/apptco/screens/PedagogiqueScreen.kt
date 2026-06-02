package com.example.apptco.screens

import android.app.Activity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
fun PedagogiqueScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Reçu de HomeScreen
        }
    }

    var selected by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = LightBackground // Fond global hérité
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()) // Pour un défilement fluide lors du déploiement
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
                        text = "📚 Activités Pédagogiques",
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

                SportSectionHeader(title = "💡 Programmes disponibles")

                // CARTE DES PROGRAMMES (Regroupés de façon pro et minimaliste)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {

                        PedagogiqueRow(
                            emoji = "🧠",
                            title = "GTech",
                            subtitle = "Apprentissage des technologies",
                            schedule = "Mardi à 17h30",
                            isSelected = selected == "gtech",
                            onClick = { selected = "gtech" }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = LightBackground)

                        PedagogiqueRow(
                            emoji = "🗣️",
                            title = "GTalk",
                            subtitle = "Pratique de la langue anglaise",
                            schedule = "Mercredi à 17h30",
                            isSelected = selected == "gtalk",
                            onClick = { selected = "gtalk" }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = LightBackground)

                        PedagogiqueRow(
                            emoji = "🏆",
                            title = "Mini-projet GET",
                            subtitle = "Concours annuel d'innovation",
                            schedule = "1x par an",
                            isSelected = selected == "miniprojet",
                            onClick = { selected = "miniprojet" }
                        )
                    }
                }

                // 📄 ZONE DES DÉTAILS ANIMÉE (Plus confortable visuellement)
                AnimatedVisibility(
                    visible = selected != null,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = CardWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            when (selected) {
                                "gtech" -> {
                                    SportSectionHeader(title = "🔎 Détails : GTech")
                                    Spacer(modifier = Modifier.height(16.dp))
                                    DetailItem(label = "🎯 Objectif", value = "Apprendre et maîtriser les technologies modernes.")
                                    DetailItem(label = "📡 Domaines", value = "Réseaux, télécommunications, développement & programmation.")
                                    DetailItem(label = "⏰ Horaire", value = "Chaque Mardi à partir de 17h30.")
                                }

                                "gtalk" -> {
                                    SportSectionHeader(title = "🔎 Détails : GTalk")
                                    Spacer(modifier = Modifier.height(16.dp))
                                    DetailItem(label = "🎯 Objectif", value = "Améliorer l'expression et la compréhension de l'anglais technique.")
                                    DetailItem(label = "🗣️ Activités", value = "Tables de conversation, enrichissement du vocabulaire, présentations orales.")
                                    DetailItem(label = "⏰ Horaire", value = "Chaque Mercredi à partir de 17h30.")
                                }

                                "miniprojet" -> {
                                    SportSectionHeader(title = "🔎 Détails : Mini-Projet GET")
                                    Spacer(modifier = Modifier.height(16.dp))

                                    DetailItem(label = "📌 Concept", value = "Grand concours annuel opposant les innovations des étudiants du GET.")
                                    DetailItem(label = "🎯 Objectif", value = "Stimuler la créativité, l'esprit d'équipe et l'application pratique des cours.")

                                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = LightBackground)

                                    Text(text = "📜 Règles du concours :", color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    Spacer(modifier = Modifier.height(8.dp))

                                    val regles = listOf("Création de projet obligatoirement en équipe", "Thématique centrée sur les Télécoms ou l'Informatique", "Soutenance finale et démonstration devant un jury d'experts")
                                    regles.forEach { regle ->
                                        Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.Top) {
                                            Text("🔹", modifier = Modifier.padding(end = 8.dp), fontSize = 12.sp)
                                            Text(text = regle, color = TextSecondary, fontSize = 13.5.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- SOUS-COMPOSANT 1 : Pour l'affichage épuré des lignes de sélection ---
@Composable
fun PedagogiqueRow(
    emoji: String,
    title: String,
    subtitle: String,
    schedule: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isSelected) AccentBlueLight.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(LightBackground, shape = RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = emoji, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = TextDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(text = subtitle, color = TextSecondary, fontSize = 13.sp)
        }

        Text(
            text = schedule,
            color = DeepBlue,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

// --- SOUS-COMPOSANT 2 : Structure le texte à l'intérieur de la carte des détails ---
@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = label, color = DeepBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = value, color = TextDark, fontSize = 14.sp, fontWeight = FontWeight.Normal)
    }
}