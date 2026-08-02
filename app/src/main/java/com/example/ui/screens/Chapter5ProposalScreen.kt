package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.HeaderBar
import com.example.ui.theme.GoldStarlight
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted
import kotlin.random.Random

@Composable
fun Chapter5ProposalScreen(
    partnerName: String,
    onPartnerNameChange: (String) -> Unit,
    onAcceptProposal: () -> Unit,
    onJournalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isProposalAccepted by remember { mutableStateOf(false) }
    var maybeButtonOffsetX by remember { mutableFloatStateOf(0f) }
    var maybeButtonOffsetY by remember { mutableFloatStateOf(0f) }

    val haptic = LocalHapticFeedback.current

    val infiniteTransition = rememberInfiniteTransition(label = "proposalGlow")
    val heartPulse by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "heartPulse"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeaderBar(
                chapterTitle = "CAPÍTULO 05",
                subtitle = "O Infinito em Nós",
                onJournalClick = onJournalClick
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Heart Emblem
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    PinkAccent.copy(alpha = 0.4f),
                                    IndigoAccent.copy(alpha = 0.2f),
                                    Color.Transparent
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Coração",
                        tint = PinkAccent,
                        modifier = Modifier.size((48 * heartPulse).dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Querida(o) ${if (partnerName.isBlank()) "Meu Amor" else partnerName},",
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 28.sp,
                    color = TextLight,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Proposal Letter Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .border(1.dp, PinkAccent.copy(alpha = 0.5f), RoundedCornerShape(28.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF191426))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = "Chegamos até aqui navegando por cada estrela da nossa história. Todas as risadas, os abraços no frio, os silêncios confortáveis e cada plano desenhado para o futuro foram apenas a preparação para este segundo.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextLight.copy(alpha = 0.95f),
                            lineHeight = 26.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Eu não quero apenas um capítulo. Quero a história inteira ao seu lado. Quero construir cada amanhã, cuidar de você em todas as estações e ter a certeza de que o meu lugar preferido no universo é onde você estiver.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextLight.copy(alpha = 0.95f),
                            lineHeight = 26.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Você aceita namorar comigo?",
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = GoldStarlight,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Partner Name Input (Customizable)
                OutlinedTextField(
                    value = partnerName,
                    onValueChange = onPartnerNameChange,
                    label = { Text("Nome do Amor da Sua Vida", color = TextMuted) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PinkAccent,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                        focusedTextColor = TextLight,
                        unfocusedTextColor = TextLight
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(32.dp))

                // The Big YES! Button
                Button(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        isProposalAccepted = true
                        onAcceptProposal()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PinkAccent,
                        contentColor = TextLight
                    ),
                    shape = RoundedCornerShape(32.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Sim",
                            tint = TextLight
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "SIM, MIL VEZES SIM! ❤️",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Playful Evasive "Talvez?" Button
                Box(
                    modifier = Modifier
                        .offset(x = maybeButtonOffsetX.dp, y = maybeButtonOffsetY.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White.copy(alpha = 0.05f))
                        .clickable {
                            // Teleport playfully when tapped!
                            maybeButtonOffsetX = (Random.nextInt(-120, 120)).toFloat()
                            maybeButtonOffsetY = (Random.nextInt(-60, 60)).toFloat()
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        }
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Talvez? (Tente me clicar 😜)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }

        if (isProposalAccepted) {
            ConfettiOverlay()
        }
    }
}
