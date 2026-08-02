package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import kotlinx.coroutines.delay

@Composable
fun SyncBreathingOrb(
    onProgressComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isHolding by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }
    val haptic = LocalHapticFeedback.current

    val infiniteTransition = rememberInfiniteTransition(label = "breathing")
    val scaleAnim by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    LaunchedEffect(isHolding) {
        if (isHolding) {
            while (isHolding && progress < 1f) {
                delay(30)
                progress += 0.015f
                if ((progress * 100).toInt() % 10 == 0) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                }
                if (progress >= 1f) {
                    progress = 1f
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onProgressComplete()
                }
            }
        } else {
            if (progress < 1f) {
                while (progress > 0f && !isHolding) {
                    delay(20)
                    progress = (progress - 0.03f).coerceAtLeast(0f)
                }
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(240.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            isHolding = true
                            tryAwaitRelease()
                            isHolding = false
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            // Radial breathing rings canvas
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)
                val baseRadius = (size.width / 2) * 0.7f
                val activeRadius = baseRadius * (if (isHolding) scaleAnim else 1f)

                // Outer expanding ring
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            PinkAccent.copy(alpha = 0.3f * progress),
                            IndigoAccent.copy(alpha = 0.1f),
                            Color.Transparent
                        ),
                        center = center,
                        radius = activeRadius * 1.4f
                    ),
                    radius = activeRadius * 1.4f,
                    center = center
                )

                // Progress Ring
                drawCircle(
                    color = PinkAccent.copy(alpha = 0.4f),
                    radius = activeRadius * (0.8f + 0.3f * progress),
                    center = center
                )
            }

            // Core Orb
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                IndigoAccent.copy(alpha = 0.8f),
                                PinkAccent.copy(alpha = 0.8f)
                            )
                        )
                    )
                    .border(2.dp, Color.White.copy(alpha = 0.3f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (progress >= 1f) "Sincronizado" else if (isHolding) "Respire fundo..." else "Toque e Segure",
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontSize = 16.sp,
                        color = TextLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextLight.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}
