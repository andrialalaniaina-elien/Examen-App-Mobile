package com.example.apptco.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SportScreen(navController: NavController) {

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkBlueVariant.toArgb()
        }
    }

    Scaffold(
        containerColor = LightBackground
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
                        text = "⚽ Sports GET",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // --- CORPS DU DASHBOARD ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // 🏀 BASKET CLICKABLE
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("basket") },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(text = "🏀 Basketball", color = TextDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.height(18.dp))
                        SportSectionHeader(title = "📊 Derniers résultats")
                        Spacer(modifier = Modifier.height(10.dp))

                        // Texte amélioré pour le match 1
                        MatchRow(matchInfo = "GET 56 - 48 ENI", details = "Terrain volley")
                        Spacer(modifier = Modifier.height(8.dp))
                        // Match 2
                        MatchRow(matchInfo = "GET 62 - 60 IST", details = "Terrain volley")

                        Spacer(modifier = Modifier.height(20.dp))
                        SportSectionHeader(title = "📅 Prochains matchs")
                        Spacer(modifier = Modifier.height(10.dp))

                        // Matchs à venir améliorés
                        MatchRow(matchInfo = "GET vs ENS", details = "10 Juin • Terrain volley")
                        Spacer(modifier = Modifier.height(8.dp))
                        MatchRow(matchInfo = "GET vs Polytech", details = "15 Juin • Terrain volley")
                    }
                }

                // ⚽ FOOTBALL CLICKABLE
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("football") },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(text = "⚽ Football", color = TextDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.height(18.dp))
                        SportSectionHeader(title = "📊 Derniers résultats")
                        Spacer(modifier = Modifier.height(10.dp))

                        MatchRow(matchInfo = "GET 2 - 1 ENI", details = "Terrain 7")
                        Spacer(modifier = Modifier.height(8.dp))
                        MatchRow(matchInfo = "GET 1 - 1 IST", details = "Terrain 7")

                        Spacer(modifier = Modifier.height(20.dp))
                        SportSectionHeader(title = "📅 Prochains matchs")
                        Spacer(modifier = Modifier.height(10.dp))

                        MatchRow(matchInfo = "GET vs ENS", details = "12 Juin • Terrain 7")
                        Spacer(modifier = Modifier.height(8.dp))
                        MatchRow(matchInfo = "GET vs Polytech", details = "18 Juin • Terrain 7")
                    }
                }
            }
        }
    }
}

// Composant local pour structurer les sous-titres en jolis badges
@Composable
fun SportSectionHeader(title: String) {
    Box(
        modifier = Modifier
            .background(color = AccentBlueLight, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = title,
            color = DeepBlue,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// --- NOUVEAU COMPOSANT : Structure le texte de chaque match de façon ultra-pro ---
@Composable
fun MatchRow(matchInfo: String, details: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // L'affiche ou le score (Gros, sombre, bien lisible)
        Text(
            text = matchInfo,
            color = TextDark,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )
        // Les détails secondaires (Plus petit, gris, discret à droite)
        Text(
            text = details,
            color = TextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal
        )
    }
}