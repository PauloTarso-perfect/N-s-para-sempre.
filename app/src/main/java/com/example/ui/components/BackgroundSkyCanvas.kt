package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import com.example.ui.theme.CelestialNavy
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LavenderStardust
import com.example.ui.theme.MidnightViolet
import com.example.ui.theme.RoseGold
import com.example.ui.theme.SpaceDark
import kotlin.random.Random

data class Star(
    val xRatio: Float,
    val yRatio: Float,
    val radius: Float,
    val baseAlpha: Float,
    val speed: Int
)

@Composable
fun BackgroundSkyCanvas(
    modifier: Modifier = Modifier,
    showConstellation: Boolean = false,
    starsCount: Int = 110
) {
    val stars = remember {
        List(starsCount) {
            Star(
                xRatio = Random.nextFloat(),
                yRatio = Random.nextFloat(),
                radius = Random.nextFloat() * 2.5f + 1f,
                baseAlpha = Random.nextFloat() * 0.5f + 0.3f,
                speed = Random.nextInt(1200, 3000)
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "sky_twinkle")
    val alphaAnim by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "twinkle"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Deep Space Radial Background Gradient
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    MidnightViolet,
                    CelestialNavy,
                    SpaceDark
                ),
                center = Offset(w * 0.5f, h * 0.3f),
                radius = w * 1.2f
            )
        )

        // Draw Twinkling Stars
        stars.forEachIndexed { index, star ->
            val factor = if (index % 2 == 0) alphaAnim else (1.3f - alphaAnim)
            val currentAlpha = (star.baseAlpha * factor).coerceIn(0.1f, 1f)
            val center = Offset(star.xRatio * w, star.yRatio * h)

            drawCircle(
                color = Color.White.copy(alpha = currentAlpha),
                radius = star.radius,
                center = center
            )

            // Occasional glow halo
            if (star.radius > 2.8f) {
                drawCircle(
                    color = LavenderStardust.copy(alpha = currentAlpha * 0.3f),
                    radius = star.radius * 2.5f,
                    center = center
                )
            }
        }

        // Draw Constelação Duda & Paulo if enabled
        if (showConstellation) {
            val starA = Offset(w * 0.35f, h * 0.25f) // Paulo's star
            val starB = Offset(w * 0.65f, h * 0.25f) // Duda's star
            val heartBottom = Offset(w * 0.5f, h * 0.38f)
            val heartMidControlLeft = Offset(w * 0.25f, h * 0.18f)
            val heartMidControlRight = Offset(w * 0.75f, h * 0.18f)

            // Glow line connecting stars
            drawLine(
                color = GoldGlow.copy(alpha = alphaAnim * 0.7f),
                start = starA,
                end = starB,
                strokeWidth = 3f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = RoseGold.copy(alpha = alphaAnim * 0.5f),
                start = starA,
                end = heartBottom,
                strokeWidth = 2f
            )
            drawLine(
                color = RoseGold.copy(alpha = alphaAnim * 0.5f),
                start = starB,
                end = heartBottom,
                strokeWidth = 2f
            )

            // Main Star A
            drawCircle(color = GoldStar, radius = 8f, center = starA)
            drawCircle(color = GoldGlow.copy(alpha = 0.4f), radius = 18f, center = starA)

            // Main Star B
            drawCircle(color = GoldStar, radius = 8f, center = starB)
            drawCircle(color = GoldGlow.copy(alpha = 0.4f), radius = 18f, center = starB)

            // Heart center glow
            drawCircle(color = RoseGold, radius = 6f, center = heartBottom)
        }
    }
}
