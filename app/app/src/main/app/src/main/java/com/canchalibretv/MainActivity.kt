
package com.canchalibretv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val Panel = Color(0xFF11243D)
private val Blue = Color(0xFF1687FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CanchaLibreTV() }
    }
}

@Composable
fun CanchaLibreTV() {
    var selected by remember { mutableStateOf("Inicio") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            background = Navy,
            surface = Panel
        )
    ) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    listOf("Inicio", "Partidos", "Ligas", "Favoritos").forEach {
                        NavigationBarItem(
                            selected = selected == it,
                            onClick = { selected = it },
                            icon = {},
                            label = { Text(it) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item {
                    Text(
                        "CANCHA LIBRE TV",
                        color = Color.White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        "TODO EL FÚTBOL EN UN SOLO LUGAR",
                        color = Blue,
                        fontSize = 11.sp
                    )
                }

                item {
                    Surface(
                        color = Panel,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text(
                                "EL FÚTBOL SE VIVE AQUÍ",
                                color = Color.White,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Partidos, resultados, calendarios y transmisiones oficiales.",
                                color = Color.LightGray
                            )
                        }
                    }
                }

                item {
                    Text(
                        selected,
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Surface(
                        color = Panel,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text("⚽ LIGA MX", color = Blue)
                            Spacer(Modifier.height(10.dp))
                            Text("Cruz Azul  VS  Chivas", color = Color.White)
                            Text("Calendario por actualizar", color = Color.LightGray)
                        }
                    }
                }

                item {
                    Text(
                        "Próximamente: resultados y enlaces oficiales de transmisión.",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
