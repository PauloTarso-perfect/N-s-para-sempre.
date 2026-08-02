package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.GoldStarlight
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import kotlin.random.Random

data class ConfettiParticle(
    val xRatio: Float,
    val initialYRatio: Float,
    val speed: Float,
    val color: Color,
    val size: Float
)

@Composable
fun ConfettiOverlay(
    modifier: Modifier = Modifier
) {
    val particles = remember {
        val colors = listOf(PinkAccent, IndigoAccent, GoldStarlight, Color.White)
        List(100) {
            ConfettiParticle(
                xRatio = Random.nextFloat(),
                initialYRatio = Random.nextFloat() * -0.5f,
                speed = Random.nextFloat() * 0.8f + 0.4f,
                color = colors[Random.nextInt(colors.size)],
                size = Random.nextFloat() * 8f + 4f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "confetti")
    val timeProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confettiTime"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        particles.forEach { p ->
            val y = ((p.initialYRatio + timeProgress * p.speed) % 1.2f) * height
            val x = (p.xRatio + kotlin.math.sin(timeProgress * 6.28f + p.xRatio * 10f) * 0.05f) * width

            drawCircle(
                color = p.color,
                radius = p.size,
                center = Offset(x, y)
            )
        }
    }
}
