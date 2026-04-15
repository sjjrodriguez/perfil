package com.example.perfilestudiante.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.perfilestudiante.ui.viewModel.PerfilViewModel

@Composable
fun DetalleScreen(
    navController: NavController,
    viewModel: PerfilViewModel = viewModel()
) {
    val perfil by viewModel.perfil.collectAsState()
    val seccionVisible by viewModel.seccionVisible.collectAsState()
    val secciones = listOf("Hobbies", "Pasatiempos", "Deportes", "Intereses")


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // Fondo de la app
    ) {
        Text(
            text = "Información Detallada",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 16.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            // Card de Información Personal
            Card(
                modifier = Modifier.padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoRow("📍", "Ciudad", perfil.ciudad)
                    InfoRow("🎂", "Edad", "${perfil.edad} años")
                    InfoRow("✉️", "Correo", perfil.correo)
                }
            }


            ScrollableTabRow(
                selectedTabIndex = secciones.indexOfFirst { it.lowercase() == seccionVisible }.coerceAtLeast(0),
                edgePadding = 16.dp,
                containerColor = Color.Transparent, // Para que se vea más limpio
                divider = {}
            ) {
                secciones.forEach { title ->
                    Tab(
                        selected = seccionVisible == title.lowercase(),
                        onClick = { viewModel.cambiarSeccion(title.lowercase()) },
                        text = { Text(title, fontWeight = FontWeight.Medium) }
                    )
                }
            }


            val listaActual = when (seccionVisible) {
                "hobbies" -> perfil.hobbies
                "pasatiempos" -> perfil.pasatiempos
                "deportes" -> perfil.deportes
                "intereses" -> perfil.intereses
                else -> emptyList()
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaActual.forEach { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        )
                    ) {
                        Text("• $item", modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }


        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(50.dp)
        ) {
            Text("Volver")
        }
    }
}

@Composable
fun InfoRow(icon: String, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(icon, modifier = Modifier.width(32.dp), fontSize = 20.sp)
        Text("$label: ", fontWeight = FontWeight.SemiBold)
        Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}