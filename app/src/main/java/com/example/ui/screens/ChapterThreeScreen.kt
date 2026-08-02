package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Drafts
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AudioSynthesizer
import com.example.ui.components.ParticleBurstCanvas
import com.example.ui.theme.*

@Composable
fun ChapterThreeScreen(
    onNextChapter: () -> Unit,
    audioSynth: AudioSynthesizer
) {
    var miniGameTab by remember { mutableIntStateOf(0) } // 0: Ligar Estrelas, 1: Flor, 2: Chave

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    color = GlassWhite10,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder)
                ) {
                    Text(
                        text = "Capítulo III • Pequenas Coisas",
                        color = CelestialCyan,
                        fontSize = 13.sp,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Gestos de Afeto",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Interaja com os pequenos momentos que constroem nosso amor.",
                    color = LavenderStardust,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Tab Selector
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf(
                    "Estrelas" to Icons.Default.Star,
                    "Flor" to Icons.Default.LocalFlorist,
                    "Segredo" to Icons.Default.Key
                ).forEachIndexed { index, (label, icon) ->
                    val isSelected = miniGameTab == index
                    Surface(
                        onClick = {
                            audioSynth.playClickSound()
                            miniGameTab = index
                        },
                        color = if (isSelected) CelestialCyan else StarlightPurple.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 10.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = if (isSelected) SpaceDark else GoldStar,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = label,
                                color = if (isSelected) SpaceDark else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            // Mini Game Area
            Card(
                colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.9f)),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    when (miniGameTab) {
                        0 -> StarConnectorGame(audioSynth = audioSynth)
                        1 -> FlowerBloomGame(audioSynth = audioSynth)
                        else -> KeyUnlockGame(audioSynth = audioSynth)
                    }
                }
            }

            // Bottom Navigation
            Button(
                onClick = {
                    audioSynth.playClickSound()
                    if (miniGameTab < 2) {
                        miniGameTab++
                    } else {
                        onNextChapter()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = CelestialCyan, contentColor = SpaceDark),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (miniGameTab < 2) "Próximo Jogo" else "Avançar para o Futuro",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
fun StarConnectorGame(audioSynth: AudioSynthesizer) {
    var connectedStars by remember { mutableStateOf(setOf<Int>()) }
    var burstTrigger by remember { mutableStateOf(false) }

    val starPositions = remember {
        listOf(
            Offset(0.25f, 0.35f), // Star 0: Paulo
            Offset(0.75f, 0.35f), // Star 1: Duda
            Offset(0.50f, 0.65f), // Star 2: Nosso Amor
            Offset(0.50f, 0.20f)  // Star 3: Tubarão SC
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        ParticleBurstCanvas(trigger = burstTrigger)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Toque em todas as estrelas para conectar a Constelação!",
                color = LavenderStardust,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Draw connections
                    if (connectedStars.contains(0) && connectedStars.contains(1)) {
                        drawLine(
                            color = GoldStar,
                            start = Offset(starPositions[0].x * w, starPositions[0].y * h),
                            end = Offset(starPositions[1].x * w, starPositions[1].y * h),
                            strokeWidth = 4f
                        )
                    }
                    if (connectedStars.contains(0) && connectedStars.contains(2)) {
                        drawLine(
                            color = RoseGold,
                            start = Offset(starPositions[0].x * w, starPositions[0].y * h),
                            end = Offset(starPositions[2].x * w, starPositions[2].y * h),
                            strokeWidth = 3f
                        )
                    }
                    if (connectedStars.contains(1) && connectedStars.contains(2)) {
                        drawLine(
                            color = RoseGold,
                            start = Offset(starPositions[1].x * w, starPositions[1].y * h),
                            end = Offset(starPositions[2].x * w, starPositions[2].y * h),
                            strokeWidth = 3f
                        )
                    }
                    if (connectedStars.contains(2) && connectedStars.contains(3)) {
                        drawLine(
                            color = CelestialCyan,
                            start = Offset(starPositions[2].x * w, starPositions[2].y * h),
                            end = Offset(starPositions[3].x * w, starPositions[3].y * h),
                            strokeWidth = 3f
                        )
                    }

                    // Draw Stars
                    starPositions.forEachIndexed { index, pos ->
                        val isConnected = connectedStars.contains(index)
                        val center = Offset(pos.x * w, pos.y * h)

                        drawCircle(
                            color = if (isConnected) GoldStar else GlassWhite20,
                            radius = if (isConnected) 18f else 12f,
                            center = center
                        )
                        if (isConnected) {
                            drawCircle(
                                color = GoldGlow.copy(alpha = 0.5f),
                                radius = 32f,
                                center = center
                            )
                        }
                    }
                }

                // Click overlay targets
                starPositions.forEachIndexed { index, pos ->
                    Box(
                        modifier = Modifier
                            .offset(
                                x = (pos.x * 280).dp,
                                y = (pos.y * 220).dp
                            )
                            .size(56.dp)
                            .clip(CircleShape)
                            .clickable {
                                audioSynth.playStarTone()
                                connectedStars = connectedStars + index
                                if (connectedStars.size == starPositions.size) {
                                    audioSynth.playUnlockSound()
                                    burstTrigger = true
                                }
                            }
                    )
                }
            }

            if (connectedStars.size == starPositions.size) {
                Surface(
                    color = StarlightPurple,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "✨ Constelação Conectada com Sucesso! ✨",
                        color = GoldStar,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun FlowerBloomGame(audioSynth: AudioSynthesizer) {
    var bloomProgress by remember { mutableFloatStateOf(0.2f) }
    var burstTrigger by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        ParticleBurstCanvas(trigger = burstTrigger)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Toque na flor para fazer nosso carinho florescer!",
                color = LavenderStardust,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(200.dp)
                    .clickable {
                        audioSynth.playStarTone()
                        if (bloomProgress < 1.0f) {
                            bloomProgress = (bloomProgress + 0.2f).coerceAtMost(1.0f)
                            if (bloomProgress >= 1.0f) {
                                audioSynth.playUnlockSound()
                                burstTrigger = true
                            }
                        }
                    }
            ) {
                Image(
                    painter = painterResource(id = com.example.R.drawable.img_flower_garden_1785698449837),
                    contentDescription = "Flor do Amor",
                    modifier = Modifier
                        .fillMaxSize()
                        .scale(bloomProgress)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            LinearProgressIndicator(
                progress = { bloomProgress },
                color = RoseGold,
                trackColor = GlassWhite10,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
            )

            if (bloomProgress >= 1.0f) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "🌸 Floresceu! O amor cresce nos pequenos detalhes.",
                    color = RoseGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun KeyUnlockGame(audioSynth: AudioSynthesizer) {
    var isUnlocked by remember { mutableStateOf(false) }
    var burstTrigger by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        ParticleBurstCanvas(trigger = burstTrigger)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Toque na chave dourada para destravar a caixa do segredo!",
                color = LavenderStardust,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(StarlightPurple)
                    .border(2.dp, if (isUnlocked) GoldStar else GlassBorder, RoundedCornerShape(24.dp))
                    .clickable {
                        if (!isUnlocked) {
                            isUnlocked = true
                            audioSynth.playUnlockSound()
                            burstTrigger = true
                        }
                    }
            ) {
                if (isUnlocked) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Key,
                            contentDescription = null,
                            tint = GoldStar,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Segredo Destravado!",
                            color = GoldStar,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            tint = LavenderStardust,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Toque para Destravar",
                            color = LavenderStardust,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
