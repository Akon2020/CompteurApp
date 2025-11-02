package com.example.compteursimple.about
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AboutScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("À propos", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text(
            "Compteur Simple est une application développée par le Groupe 4 pour le cours de programmation mobile.\n\n" +
                    "Elle vous permet d’incrémenter ou de réinitialiser un compteur en un clic.\n",
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Text("Membres du groupe", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text(
            "1. AKONKWA USHINDI Isaac\n" +
                    "2. AKSANTI ZAGABE Julienne\n" +
                    "3. BAGALWA CIBALONZA Ange\n" +
                    "4. NANTEGE MAPENDO Anuarite\n" +
                    "5. WANDJO LUBANDA Samuel"
        )
        Spacer(Modifier.height(30.dp))
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Retour")
        }
    }
}
