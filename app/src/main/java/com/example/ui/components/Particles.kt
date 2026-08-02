package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.example.ui.theme.GoldStar
import com.example.ui.theme.RoseGold
import com.example.ui.theme.SoftPink
import com.example.ui.theme.VioletAccent
import kotlin.random.Random

data class Particle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var alpha: Float,
    var size: Float,
    val color: Color,
    val isHeart: Boolean = false
)

@Composable
fun ParticleBurstCanvas(
    trigger: Boolean,
    modifier: Modifier = Modifier,
    particleCount: Int = 70
) {
    if (!trigger) return

    val particles = remember(trigger) {
        List(particleCount) {
            Particle(
                x = 0.5f,
                y = 0.5f,
                vx = (Random.nextFloat() - 0.5f) * 0.02f,
                vy = (Random.nextFloat() - 0.7f) * 0.02f,
                alpha = 1.0f,
                size = Random.nextFloat() * 12f + 6f,
                color = listOf(GoldStar, RoseGold, SoftPink, VioletAccent).random(),
                isHeart = Random.nextBoolean()
            )
        }
    }

    val transition = rememberInfiniteTransition(label = "particle_anim")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "progress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        particles.forEach { p ->
            val px = (p.x + p.vx * progress * 60) * w
            val py = (p.y + p.vy * progress * 60 + 0.0005f * progress * progress * 600) * h
            val pAlpha = (1.0f - progress).coerceIn(0f, 1f)

            if (p.isHeart) {
                drawHeart(
                    center = Offset(px, py),
                    size = p.size * (1f - progress * 0.3f),
                    color = p.color.copy(alpha = pAlpha)
                )
            } else {
                drawCircle(
                    color = p.color.copy(alpha = pAlpha),
                    radius = p.size * (1f - progress * 0.2f),
                    center = Offset(px, py)
                )
            }
        }
    }
}

fun DrawScope.drawHeart(center: Offset, size: Float, color: Color) {
    val path = Path().apply {
        val w = size
        val h = size
        moveTo(center.x, center.y + h / 4)
        cubicTo(
            center.x - w / 2, center.y - h / 2,
            center.x - w, center.y + h / 6,
            center.x, center.y + h / 2
        )
        cubicTo(
            center.x + w, center.y + h / 6,
            center.x + w / 2, center.y - h / 2,
            center.x, center.y + h / 4
        )
        close()
    }
    drawPath(path = path, color = color)
}
