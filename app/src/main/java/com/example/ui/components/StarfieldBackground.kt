package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.DarkVoid
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import kotlin.random.Random

data class Star(
    val xRatio: Float,
    val yRatio: Float,
    val radius: Float,
    val alphaSpeed: Float,
    val baseAlpha: Float
)

@Composable
fun StarfieldBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val stars = remember {
        List(70) {
            Star(
                xRatio = Random.nextFloat(),
                yRatio = Random.nextFloat(),
                radius = Random.nextFloat() * 2.5f + 1f,
                alphaSpeed = Random.nextFloat() * 1.5f + 0.5f,
                baseAlpha = Random.nextFloat() * 0.5f + 0.3f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "stars")
    val pulseAnim by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val rotateAnim by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(40000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotate"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkVoid)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // Cosmic atmospheric gradient glows
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        IndigoAccent.copy(alpha = 0.18f * pulseAnim),
                        Color.Transparent
                    ),
                    center = Offset(width * 0.2f, height * 0.25f),
                    radius = width * 0.8f
                ),
                radius = width * 0.8f,
                center = Offset(width * 0.2f, height * 0.25f)
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        PinkAccent.copy(alpha = 0.14f * pulseAnim),
                        Color.Transparent
                    ),
                    center = Offset(width * 0.8f, height * 0.75f),
                    radius = width * 0.7f
                ),
                radius = width * 0.7f,
                center = Offset(width * 0.8f, height * 0.75f)
            )

            // Draw Stars
            stars.forEach { star ->
                val x = star.xRatio * width
                val y = star.yRatio * height
                val alpha = (star.baseAlpha * pulseAnim).coerceIn(0.1f, 1f)

                drawCircle(
                    color = Color.White.copy(alpha = alpha),
                    radius = star.radius,
                    center = Offset(x, y)
                )
            }
        }

        content()
    }
}
