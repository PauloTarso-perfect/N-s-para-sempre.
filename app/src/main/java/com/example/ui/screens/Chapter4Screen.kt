package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.HeaderBar
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

data class TimeMilestone(
    val stage: String,
    val timeLabel: String,
    val headline: String,
    val description: String
)

@Composable
fun Chapter4Screen(
    onNextChapter: () -> Unit,
    onJournalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val milestones = remember {
        listOf(
            TimeMilestone(
                stage = "Fase 01",
                timeLabel = "O Início da Jornada",
                headline = "Dois Universos que se Cruzaram",
                description = "Entre bilhões de caminhos possíveis, nossos passos se encontraram exatamente no momento em que deveriam."
            ),
            TimeMilestone(
                stage = "Fase 02",
                timeLabel = "Dias & Risadas Sharing",
                headline = "Construindo o Nosso Porto Seguro",
                description = "Cada mensagem de bom dia, cada abraço demorado e cada risada sem motivo construíram um lar indestrutível."
            ),
            TimeMilestone(
                stage = "Fase 03",
                timeLabel = "O Hoje & O Amanhã",
                headline = "A Certeza do Para Sempre",
                description = "O tempo não apagou o nosso brilho; apenas confirmou que fomos feitos para amar além de qualquer órbita."
            )
        )
    }

    var sliderValue by remember { mutableFloatStateOf(0f) }
    val currentIndex = (sliderValue * (milestones.size - 1)).toInt().coerceIn(0, milestones.size - 1)
    val activeMilestone = milestones[currentIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        HeaderBar(
            chapterTitle = "CAPÍTULO 04",
            subtitle = "A Máquina do Tempo",
            onJournalClick = onJournalClick
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.08f))
                    .border(1.dp, PinkAccent.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = "Relógio",
                    tint = PinkAccent,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            AnimatedContent(targetState = activeMilestone, label = "timeMilestone") { ms ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF161622))
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = ms.stage.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = IndigoAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = ms.headline,
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 22.sp,
                            color = TextLight,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = ms.description,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextMuted,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Deslize o tempo para reviver nossa jornada:",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )

            Spacer(modifier = Modifier.height(12.dp))

            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..1f,
                colors = SliderDefaults.colors(
                    thumbColor = PinkAccent,
                    activeTrackColor = IndigoAccent,
                    inactiveTrackColor = Color.White.copy(alpha = 0.1f)
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Button(
                onClick = onNextChapter,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PinkAccent,
                    contentColor = TextLight
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "CHEGAMOS AO HOJE: O PEDIDO",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Next"
                    )
                }
            }
        }
    }
}
