package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AudioSynthesizer
import com.example.ui.components.ParticleBurstCanvas
import com.example.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun ChapterSixScreen(
    onAcceptProposal: () -> Unit,
    audioSynth: AudioSynthesizer
) {
    var isUnlocked by remember { mutableStateOf(false) }
    var burstTrigger by remember { mutableStateOf(false) }
    var noClickCount by remember { mutableIntStateOf(0) }

    // Evasive No button phrases
    val noPhrases = remember {
        listOf(
            "Não",
            "Tem certeza? 👀",
            "Última chance de mudar de ideia 👀",
            "Não, essa opção tá com defeito de fábrica.",
            "O universo já votou e não foi nisso.",
            "Tenta de novo, mas com o coração.",
            "Essa aqui só existe pra você perceber que quer clicar na outra."
        )
    }

    // Evasive position offset & scale animation values
    val noScale by animateFloatAsState(
        targetValue = when (noClickCount) {
            0 -> 1.0f
            1 -> 0.85f
            2 -> 0.70f
            3 -> 0.55f
            else -> 0.45f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "no_scale"
    )

    val yesScale by animateFloatAsState(
        targetValue = 1.0f + (noClickCount * 0.08f).coerceAtMost(0.4f),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "yes_scale"
    )

    val noOffsetX by animateFloatAsState(
        targetValue = when (noClickCount % 3) {
            1 -> 60f
            2 -> -70f
            else -> 0f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "no_offset_x"
    )

    val noOffsetY by animateFloatAsState(
        targetValue = when (noClickCount % 4) {
            1 -> -20f
            2 -> 30f
            3 -> -40f
            else -> 0f
        },
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "no_offset_y"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        ParticleBurstCanvas(trigger = burstTrigger, particleCount = 100)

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
                        text = "Capítulo VI • A Pergunta",
                        color = GoldStar,
                        fontSize = 13.sp,
                        letterSpacing = 1.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (isUnlocked) "O Momento Especial" else "O Segredo Guardado",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            // Central Area: Lock Box vs Proposal Card
            AnimatedContent(
                targetState = isUnlocked,
                transitionSpec = {
                    fadeIn(animationSpec = tween(600)) + scaleIn(initialScale = 0.85f) togetherWith
                            fadeOut(animationSpec = tween(300))
                },
                label = "unlock_anim"
            ) { unlocked ->
                if (!unlocked) {
                    // Lock Box Card
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CelestialNavy.copy(alpha = 0.95f)),
                        shape = RoundedCornerShape(24.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, GoldGlow.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                isUnlocked = true
                                audioSynth.playUnlockSound()
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .clip(RoundedCornerShape(16.dp))
                            ) {
                                Image(
                                    painter = painterResource(id = com.example.R.drawable.img_time_capsule_1785698462853),
                                    contentDescription = "Caixa do Segredo",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(Color.Transparent, CelestialNavy)
                                            )
                                        )
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Icon(
                                imageVector = Icons.Default.Key,
                                contentDescription = null,
                                tint = GoldStar,
                                modifier = Modifier.size(48.dp)
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Toque na chave para abrir o segredo...",
                                color = GoldStar,
                                fontSize = 18.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Esta caixa guarda a pergunta mais importante da nossa história.",
                                color = LavenderStardust,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    // Proposal Core Card
                    Card(
                        colors = CardDefaults.cardColors(containerColor = StarlightPurple.copy(alpha = 0.95f)),
                        shape = RoundedCornerShape(28.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, RoseGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Favorite,
                                contentDescription = null,
                                tint = RoseGold,
                                modifier = Modifier.size(54.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Duda...",
                                color = Color.White,
                                fontSize = 32.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Você aceita namorar comigo?",
                                color = GoldStar,
                                fontSize = 24.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                lineHeight = 32.sp
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Para transformar cada dia num capítulo inesquecível do nosso amor.",
                                color = LavenderStardust,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Buttons Section
            if (isUnlocked) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Yes Button
                        Button(
                            onClick = {
                                audioSynth.playRomanticCelebrationMelody()
                                burstTrigger = true
                                onAcceptProposal()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoseGold, contentColor = SpaceDark),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .scale(yesScale)
                                .weight(1f)
                                .padding(end = 8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 8.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "SIM! ❤️", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            }
                        }

                        // Playful Evasive No Button
                        Button(
                            onClick = {
                                audioSynth.playClickSound()
                                noClickCount++
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GlassWhite10,
                                contentColor = LavenderStardust
                            ),
                            shape = RoundedCornerShape(20.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorder),
                            modifier = Modifier
                                .offset { IntOffset(noOffsetX.roundToInt(), noOffsetY.roundToInt()) }
                                .scale(noScale)
                                .weight(1f)
                                .padding(start = 8.dp)
                        ) {
                            Text(
                                text = noPhrases.getOrElse(noClickCount) { noPhrases.last() },
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                    }

                    if (noClickCount > 0) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = noPhrases.getOrElse(noClickCount) { noPhrases.last() },
                            color = GoldStar,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                Button(
                    onClick = {
                        isUnlocked = true
                        audioSynth.playUnlockSound()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldStar, contentColor = SpaceDark),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Abrir com a Chave Dourada ✨",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }
            }
        }
    }
}
