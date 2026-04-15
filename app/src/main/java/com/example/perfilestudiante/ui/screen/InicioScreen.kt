package com.example.perfilestudiante.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.perfilestudiante.R
import com.example.perfilestudiante.ui.viewModel.PerfilViewModel
import kotlin.math.roundToInt

@Composable
fun InicioScreen(
    navController: NavController,
    viewModel: PerfilViewModel = viewModel()
) {
    val perfil by viewModel.perfil.collectAsState()
    val seccionVisible by viewModel.seccionVisible.collectAsState()
    val secciones = listOf("Hobbies", "Pasatiempos", "Deportes", "Intereses")

    val configuration = LocalConfiguration.current
    val density = LocalDensity.current
    val screenHeightPx = with(density) { configuration.screenHeightDp.dp.toPx() }

    // Control de arrastre
    var offsetY by remember { mutableStateOf(0f) }

    Box(modifier = Modifier.fillMaxSize()) {

        // --- CAPA 1: INICIO (ESTÁTICA AL FONDO) ---
        Column(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    AsyncImage(
                        model = perfil.imagenUrl,
                        contentDescription = null,
                        error = painterResource(R.drawable.usuario_default),
                        modifier = Modifier.size(150.dp).clip(CircleShape).border(4.dp, MaterialTheme.colorScheme.primary, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(perfil.nombre, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text(perfil.programa, style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        // --- CAPA 2: TU DETALLE SCREEN (EL PANEL QUE SUBE) ---
        Box(
            modifier = Modifier
                .offset { IntOffset(0, (screenHeightPx + offsetY - 220f).roundToInt()) }
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .border(1.dp, Color.LightGray.copy(0.2f), RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {

                // EL BOTÓN AZUL (EL TIRADOR)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                        .pointerInput(Unit) {
                            detectVerticalDragGestures { change, dragAmount ->
                                change.consume()
                                val nextValue = offsetY + dragAmount
                                if (nextValue <= 0 && nextValue > -screenHeightPx + 250f) {
                                    offsetY = nextValue
                                }
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("↑ ARRASTRA PARA VER DETALLES ↑", color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                }

                // CONTENIDO DE TU DETALLE SCREEN (DENTRO DEL PANEL)
                Column(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "Información Detallada",
                        modifier = Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 16.dp),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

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
                        containerColor = Color.Transparent,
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
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f))
                            ) {
                                Text("• $item", modifier = Modifier.padding(16.dp))
                            }
                        }
                    }

                    // Botón para bajar el panel
                    OutlinedButton(
                        onClick = { offsetY = 0f },
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text("Cerrar Detalles")
                    }
                }
            }
        }
    }
}