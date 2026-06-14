package com.example.animacionlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

// ========================================
// MENÚ PRINCIPAL - SELECCIÓN DE EJERCICIOS
// ========================================

enum class Pantalla {
    MENU,
    EJERCICIO1,
    EJERCICIO2,
    EJERCICIO3,
    EJERCICIO4,
    JUEGO_FINAL
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LaboratorioAnimaciones()
            }
        }
    }
}

@Composable
fun LaboratorioAnimaciones() {
    var pantallaActual by remember { mutableStateOf(Pantalla.MENU) }

    when (pantallaActual) {
        Pantalla.MENU -> MenuPrincipal(onSelect = { pantallaActual = it })
        Pantalla.EJERCICIO1 -> Ejercicio1AnimacionVisibilidad(onBack = { pantallaActual = Pantalla.MENU })
        Pantalla.EJERCICIO2 -> Ejercicio2CambioColor(onBack = { pantallaActual = Pantalla.MENU })
        Pantalla.EJERCICIO3 -> Ejercicio3TamanoPosicion(onBack = { pantallaActual = Pantalla.MENU })
        Pantalla.EJERCICIO4 -> Ejercicio4AnimatedContent(onBack = { pantallaActual = Pantalla.MENU })
        Pantalla.JUEGO_FINAL -> JuegoFinal(onBack = { pantallaActual = Pantalla.MENU })
    }
}

// ========================================
// MENÚ PRINCIPAL
// ========================================

@Composable
fun MenuPrincipal(onSelect: (Pantalla) -> Unit) {
    val escalaBoton by animateFloatAsState(
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "escala"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF1A1A2E), Color(0xFF0D0D1A))
                )
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "📱 LABORATORIO DE\n    ANIMACIONES",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            letterSpacing = 2.sp,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        // Botón Ejercicio 1
        BotonMenu(
            texto = "📖 EJERCICIO 1: AnimatedVisibility",
            descripcion = "Mostrar/Ocultar con fade",
            color = Color(0xFF2196F3),
            escala = escalaBoton,
            onClick = { onSelect(Pantalla.EJERCICIO1) }
        )

        // Botón Ejercicio 2
        BotonMenu(
            texto = "🎨 EJERCICIO 2: animateColorAsState",
            descripcion = "Cambio de color suave",
            color = Color(0xFF4CAF50),
            escala = escalaBoton,
            onClick = { onSelect(Pantalla.EJERCICIO2) }
        )

        // Botón Ejercicio 3
        BotonMenu(
            texto = "📐 EJERCICIO 3: Tamaño y Posición",
            descripcion = "Mover y escalar elementos",
            color = Color(0xFFFF9800),
            escala = escalaBoton,
            onClick = { onSelect(Pantalla.EJERCICIO3) }
        )

        // Botón Ejercicio 4
        BotonMenu(
            texto = "🔄 EJERCICIO 4: AnimatedContent",
            descripcion = "Transición entre estados",
            color = Color(0xFF9C27B0),
            escala = escalaBoton,
            onClick = { onSelect(Pantalla.EJERCICIO4) }
        )

        // Botón Juego Final
        BotonMenu(
            texto = "🎮 EJERCICIO FINAL: Videojuego",
            descripcion = "¡Atrapa el Tesoro!",
            color = Color(0xFFE53935),
            escala = escalaBoton,
            onClick = { onSelect(Pantalla.JUEGO_FINAL) }
        )
    }
}

@Composable
fun BotonMenu(
    texto: String,
    descripcion: String,
    color: Color,
    escala: Float,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(80.dp)
            .scale(escala),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = texto,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = descripcion,
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

// ========================================
// EJERCICIO 1: AnimatedVisibility
// ========================================

@Composable
fun Ejercicio1AnimacionVisibilidad(onBack: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "📖 EJERCICIO 1: AnimatedVisibility",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Button(
            onClick = { visible = !visible },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
        ) {
            Text(if (visible) "OCULTAR" else "MOSTRAR", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(40.dp))

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .background(
                        color = Color(0xFF2196F3),
                        shape = RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("✨", fontSize = 50.sp)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
            Text("⬅️ VOLVER AL MENÚ")
        }
    }
}

// ========================================
// EJERCICIO 2: animateColorAsState
// ========================================

@Composable
fun Ejercicio2CambioColor(onBack: () -> Unit) {
    var esAzul by remember { mutableStateOf(true) }

    val colorAnimado by animateColorAsState(
        targetValue = if (esAzul) Color(0xFF2196F3) else Color(0xFF4CAF50),
        animationSpec = tween(800),
        label = "color"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🎨 EJERCICIO 2: animateColorAsState",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Box(
            modifier = Modifier
                .size(200.dp)
                .background(colorAnimado, shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(if (esAzul) "AZUL" else "VERDE", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { esAzul = !esAzul },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("CAMBIAR COLOR", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
            Text("⬅️ VOLVER AL MENÚ")
        }
    }
}

// ========================================
// EJERCICIO 3: Tamaño y Posición
// ========================================

@Composable
fun Ejercicio3TamanoPosicion(onBack: () -> Unit) {
    var agrandado by remember { mutableStateOf(false) }
    var movido by remember { mutableStateOf(false) }

    val escala by animateFloatAsState(
        targetValue = if (agrandado) 1.5f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy),
        label = "escala"
    )

    val offsetX by animateFloatAsState(
        targetValue = if (movido) 120f else 0f,
        animationSpec = spring(),
        label = "offsetX"
    )

    val offsetY by animateFloatAsState(
        targetValue = if (movido) 150f else 0f,
        animationSpec = spring(),
        label = "offsetY"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "📐 EJERCICIO 3: Tamaño y Posición",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Box(
            modifier = Modifier
                .offset(x = offsetX.dp, y = offsetY.dp)
                .size(100.dp)
                .scale(escala)
                .background(Color(0xFFFF9800), shape = RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("📦", fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(60.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { agrandado = !agrandado },
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
            ) {
                Text(if (agrandado) "ENCOGER" else "AGRANDAR")
            }

            Button(
                onClick = { movido = !movido },
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text(if (movido) "REGRESAR" else "MOVER")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
            Text("⬅️ VOLVER AL MENÚ")
        }
    }
}

// ========================================
// EJERCICIO 4: AnimatedContent
// ========================================

enum class Estado {
    CARGANDO, CONTENIDO, ERROR
}

@Composable
fun Ejercicio4AnimatedContent(onBack: () -> Unit) {
    var estado by remember { mutableStateOf(Estado.CARGANDO) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🔄 EJERCICIO 4: AnimatedContent",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        Box(
            modifier = Modifier
                .size(250.dp)
                .background(Color.Black.copy(alpha = 0.3f), shape = RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = estado,
                transitionSpec = {
                    fadeIn() + scaleIn() togetherWith fadeOut() + scaleOut()
                },
                label = "content"
            ) { estadoActual ->
                when (estadoActual) {
                    Estado.CARGANDO -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = Color(0xFFFF9800))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("CARGANDO...", color = Color.White)
                        }
                    }
                    Estado.CONTENIDO -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("✅", fontSize = 50.sp)
                            Text("¡CONTENIDO CARGADO!", color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                        }
                    }
                    Estado.ERROR -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("❌", fontSize = 50.sp)
                            Text("ERROR AL CARGAR", color = Color(0xFFE53935), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = { estado = Estado.CARGANDO },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))
            ) {
                Text("⏳ CARGANDO", fontSize = 12.sp)
            }
            Button(
                onClick = { estado = Estado.CONTENIDO },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Text("✅ CONTENIDO", fontSize = 12.sp)
            }
            Button(
                onClick = { estado = Estado.ERROR },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935))
            ) {
                Text("❌ ERROR", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)) {
            Text("⬅️ VOLVER AL MENÚ")
        }
    }
}

// ========================================
// EJERCICIO FINAL: VIDEOJUEGO
// ========================================

enum class EstadoJuego {
    INICIO, JUGANDO, GANASTE, PERDISTE
}

@Composable
fun JuegoFinal(onBack: () -> Unit) {
    var estadoJuego by remember { mutableStateOf(EstadoJuego.INICIO) }
    var puntuacion by remember { mutableStateOf(0) }
    var tiempoRestante by remember { mutableStateOf(30f) }
    var posicionX by remember { mutableStateOf(0f) }
    var posicionY by remember { mutableStateOf(0f) }
    var combo by remember { mutableStateOf(0) }
    var rotacion by remember { mutableStateOf(0f) }

    val tesoroX by animateFloatAsState(
        targetValue = posicionX,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy),
        label = "tesoroX"
    )

    val tesoroY by animateFloatAsState(
        targetValue = posicionY,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy),
        label = "tesoroY"
    )

    LaunchedEffect(estadoJuego) {
        if (estadoJuego == EstadoJuego.JUGANDO) {
            while (tiempoRestante > 0 && estadoJuego == EstadoJuego.JUGANDO) {
                delay(100)
                tiempoRestante -= 0.1f
                rotacion = (rotacion + 10) % 360f
            }
            if (tiempoRestante <= 0 && estadoJuego == EstadoJuego.JUGANDO) {
                estadoJuego = EstadoJuego.PERDISTE
            }
        }
    }

    LaunchedEffect(estadoJuego, puntuacion) {
        if (estadoJuego == EstadoJuego.JUGANDO) {
            while (estadoJuego == EstadoJuego.JUGANDO) {
                delay(700)
                posicionX = Random.nextInt(-180, 180).toFloat()
                posicionY = Random.nextInt(-250, 120).toFloat()
            }
        }
    }

    val colorFondo by animateColorAsState(
        targetValue = when {
            combo >= 10 -> Color(0xFFFF5722)
            combo >= 5 -> Color(0xFF9C27B0)
            else -> Color(0xFF1A1A2E)
        },
        animationSpec = tween(500),
        label = "colorFondo"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(16.dp)
    ) {
        when (estadoJuego) {
            EstadoJuego.INICIO -> PantallaJuegoInicio(
                onStart = {
                    estadoJuego = EstadoJuego.JUGANDO
                    puntuacion = 0
                    tiempoRestante = 30f
                    combo = 0
                    posicionX = 0f
                    posicionY = 0f
                }
            )

            EstadoJuego.JUGANDO -> PantallaJuegoPrincipal(
                puntuacion = puntuacion,
                tiempoRestante = tiempoRestante,
                combo = combo,
                tesoroX = tesoroX,
                tesoroY = tesoroY,
                rotacion = rotacion,
                onTesoroClick = {
                    puntuacion++
                    combo++
                }
            )

            EstadoJuego.GANASTE -> PantallaJuegoResultado(
                puntuacion = puntuacion,
                esVictoria = true,
                onReplay = {
                    estadoJuego = EstadoJuego.JUGANDO
                    puntuacion = 0
                    tiempoRestante = 30f
                    combo = 0
                },
                onExit = onBack
            )

            EstadoJuego.PERDISTE -> PantallaJuegoResultado(
                puntuacion = puntuacion,
                esVictoria = false,
                onReplay = {
                    estadoJuego = EstadoJuego.JUGANDO
                    puntuacion = 0
                    tiempoRestante = 30f
                    combo = 0
                },
                onExit = onBack
            )
        }
    }
}

@Composable
fun PantallaJuegoInicio(onStart: () -> Unit) {
    val escalaBoton by animateFloatAsState(
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "escala"
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🏆", fontSize = 70.sp)
        Text("ATRAPA EL", fontSize = 42.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700))
        Text("TESORO", fontSize = 52.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFFFD700))

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.7f)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("📜 REGLAS", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold)
                Text("✨ Toca el tesoro dorado", color = Color.White.copy(0.9f))
                Text("✨ Sube tu combo para más puntos", color = Color.White.copy(0.9f))
                Text("✨ Sobrevive 30 segundos", color = Color.White.copy(0.9f))
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onStart,
            modifier = Modifier.width(200.dp).height(60.dp).scale(escalaBoton),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722)),
            shape = RoundedCornerShape(30.dp)
        ) {
            Text("🎮 JUGAR", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PantallaJuegoPrincipal(
    puntuacion: Int,
    tiempoRestante: Float,
    combo: Int,
    tesoroX: Float,
    tesoroY: Float,
    rotacion: Float,
    onTesoroClick: () -> Unit
) {
    val tiempoColor = when {
        tiempoRestante > 20 -> Color(0xFF4CAF50)
        tiempoRestante > 10 -> Color(0xFFFF9800)
        else -> Color(0xFFE53935)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column { Text("💎 PUNTOS", fontSize = 12.sp, color = Color.White.copy(0.7f)); Text("$puntuacion", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700)) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) { Text("⏱️ TIEMPO", fontSize = 12.sp, color = Color.White.copy(0.7f)); Text("${tiempoRestante.toInt()}", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = tiempoColor) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) { Text("⚡ COMBO", fontSize = 12.sp, color = Color.White.copy(0.7f)); Text("x$combo", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF5722)) }
            }
        }

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .offset(x = tesoroX.dp, y = tesoroY.dp)
                    .size(70.dp)
                    .rotate(rotacion)
                    .background(Color(0xFFFFD700), shape = CircleShape)
                    .clickable { onTesoroClick() },
                contentAlignment = Alignment.Center
            ) {
                Text("💎", fontSize = 35.sp)
            }
        }

        LinearProgressIndicator(
            progress = { tiempoRestante / 30f },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = tiempoColor,
            trackColor = Color.White.copy(alpha = 0.2f)
        )
    }
}

@Composable
fun PantallaJuegoResultado(
    puntuacion: Int,
    esVictoria: Boolean,
    onReplay: () -> Unit,
    onExit: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (esVictoria) {
            Text("🎉 VICTORIA 🎉", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFFD700))
            Text("$puntuacion puntos", fontSize = 32.sp, color = Color.White, modifier = Modifier.padding(vertical = 30.dp))
        } else {
            Text("💀 GAME OVER 💀", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE53935))
            Text("$puntuacion puntos", fontSize = 32.sp, color = Color.White, modifier = Modifier.padding(vertical = 30.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = onReplay,
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (esVictoria) Color(0xFF4CAF50) else Color(0xFFFF5722))
            ) {
                Text("🔄 REINTENTAR", fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = onExit,
                modifier = Modifier.weight(1f).height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("🏠 MENÚ", fontWeight = FontWeight.Bold)
            }
        }
    }
}