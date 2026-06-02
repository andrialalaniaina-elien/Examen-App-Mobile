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
fun BasketScreen() {

    // --- HARMONISATION DE LA BARRE D'ÉTAT SANS DOUBLONS ---
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb() // Utilise la couleur globale de HomeScreen
        }
    }

    // Structure de données optimisée pour découper le texte proprement
    val matchs = listOf(
        Triple("L1 vs L2", "56 - 48", "01 Juin"),
        Triple("L3 vs M1", "60 - 52", "02 Juin"),
        Triple("LP1 vs MP1", "45 - 50", "03 Juin")
    )

    val classement = listOf(
        Pair("1. L1", "9 pts"),
        Pair("2. M1", "7 pts"),
        Pair("3. L2", "6 pts"),
        Pair("4. LP1", "5 pts"),
        Pair("5. MP1", "4 pts")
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
            // --- HEADER AVEC DÉGRADÉ ---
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
                        text = "🏀 GET - Basketball",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // --- CORPS DES STATISTIQUES ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // 📅 CARTE MATCHS
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        SportSectionHeader(title = "📅 Matchs récents")

                        Spacer(modifier = Modifier.height(16.dp))

                        matchs.forEachIndexed { index, match ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Équipes (Gros et sombre)
                                Text(text = match.first, color = TextDark, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)

                                // Score mis en valeur au centre/droite
                                Text(text = match.second, color = DeepBlue, fontSize = 15.sp, fontWeight = FontWeight.Bold)

                                // Date (Discrète et grise)
                                Text(text = match.third, color = TextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Normal)
                            }

                            // Ligne de séparation subtile entre les matchs (sauf le dernier)
                            if (index < matchs.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 12.dp),
                                    color = LightBackground,
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }

                // 🏆 CARTE CLASSEMENT
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        SportSectionHeader(title = "🏆 Classement Général")

                        Spacer(modifier = Modifier.height(16.dp))

                        classement.forEachIndexed { index, item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Nom de l'équipe (et sa position)
                                Text(
                                    text = item.first,
                                    color = if(index == 0) DeepBlue else TextDark, // Premier en bleu
                                    fontSize = 15.sp,
                                    fontWeight = if(index == 0) FontWeight.Bold else FontWeight.Medium
                                )

                                // Nombre de points
                                Text(
                                    text = item.second,
                                    color = TextDark,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            if (index < classement.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    color = LightBackground,
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}