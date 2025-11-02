package com.example.compteursimple.home
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compteursimple.ui.theme.AppBlue
import com.example.compteursimple.ui.theme.AppRed

@Composable
fun HomeScreen(onAboutClick: () -> Unit) {
    var count by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Compteur actuel :", fontSize = 18.sp)
        Text(
            text = "$count",
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            color = AppBlue
        )
        Spacer(Modifier.height(24.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = { count++ }) {
                Text("Incrémenter")
            }
            Button(
                onClick = { count = 0 },
                colors = ButtonDefaults.buttonColors(containerColor = AppRed)
            ) {
                Text("Réinitialiser")
            }
        }
        Spacer(Modifier.height(32.dp))
        TextButton(onClick = onAboutClick) {
            Text("À propos de l'application")
        }
    }
}
