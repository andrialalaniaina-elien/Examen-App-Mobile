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
fun ExcursionScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Hérité de HomeScreen
        }
    }

    Scaffold(
        containerColor = LightBackground // Hérité de HomeScreen
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()) // Permet de faire défiler confortablement toutes les infos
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
                        text = "🚌 Excursion GET 2026",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // --- CORPS DES INFORMATIONS ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // 📍 CARTE 1 : LOGISTIQUE & INFOS CLÉS (Regroupement de Destination, Date, Frais)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "📍 Organisation")
                        Spacer(modifier = Modifier.height(16.dp))

                        ExcursionInfoRow(label = "Destination", value = "Naturia Palm")
                        Text(text = "Antanambao RN3", color = TextSecondary, fontSize = 13.sp, modifier = Modifier.align(Alignment.End))

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = LightBackground)
                        ExcursionInfoRow(label = "Date & Heure", value = "19 Juin 2026")
                        Text(text = "🚍 Départ : 06h00", color = TextSecondary, fontSize = 13.sp, modifier = Modifier.align(Alignment.End))

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = LightBackground)
                        ExcursionInfoRow(label = "Participation", value = "20 000 Ariary")
                        Text(text = "🍽️ Repas inclus", color = DeepBlue, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.align(Alignment.End))
                    }
                }

                // 🎯 CARTE 2 : LISTE DES ACTIVITÉS SUR PLACE
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "🎯 Activités sur place")
                        Spacer(modifier = Modifier.height(16.dp))

                        val activites = listOf("⚽ Football", "🏀 Basketball", "🏊 Piscine", "🎲 Grands jeux par le GET", "📸 Photos & Détente")
                        activites.forEachIndexed { index, activite ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = "•", color = DeepBlue, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(end = 12.dp))
                                Text(text = activite, color = TextDark, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                            }
                            if (index < activites.lastIndex) {
                                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = LightBackground.copy(alpha = 0.5f))
                            }
                        }
                    }
                }

                // 📢 CARTE 3 : RÈGLES & NOTES IMPORTANTES
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        SportSectionHeader(title = "📢 Informations importantes")
                        Spacer(modifier = Modifier.height(16.dp))

                        val notes = listOf("Excursion annuelle officielle du GET", "Réservation obligatoire en avance", "Attention : Places limitées", "Respect strict des consignes de sécurité")
                        notes.forEach { note ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(text = "-", modifier = Modifier.padding(end = 10.dp), fontSize = 14.sp)
                                Text(text = note, color = TextSecondary, fontSize = 14.sp, fontWeight = FontWeight.Normal)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Composant local réutilisable pour aligner la logistique (Libellé à gauche, Donnée à droite)
@Composable
fun ExcursionInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = TextSecondary, fontSize = 15.sp)
        Text(text = value, color = TextDark, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}