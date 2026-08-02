package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import kotlin.math.hypot

data class StarNode(
    val id: Int,
    val xRatio: Float,
    val yRatio: Float,
    val label: String,
    val dateText: String,
    val detailText: String
)

@Composable
fun ConstellationCanvas(
    nodes: List<StarNode>,
    connectedNodeIds: Set<Int>,
    onNodeSelected: (StarNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val glowAnim by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Box(modifier = modifier.fillMaxSize()) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .pointerInput(nodes) {
                    detectTapGestures { tapOffset ->
                        val width = size.width
                        val height = size.height

                        nodes.forEach { node ->
                            val nx = node.xRatio * width
                            val ny = node.yRatio * height
                            val dist = hypot(tapOffset.x - nx, tapOffset.y - ny)
                            if (dist < 80f) {
                                onNodeSelected(node)
                            }
                        }
                    }
                }
        ) {
            val width = size.width
            val height = size.height

            // Draw connection lines between connected nodes
            val connectedList = nodes.filter { connectedNodeIds.contains(it.id) }
            for (i in 0 until connectedList.size - 1) {
                val start = connectedList[i]
                val end = connectedList[i + 1]

                drawLine(
                    color = IndigoAccent.copy(alpha = 0.8f),
                    start = Offset(start.xRatio * width, start.yRatio * height),
                    end = Offset(end.xRatio * width, end.yRatio * height),
                    strokeWidth = 3f,
                    cap = StrokeCap.Round
                )
            }

            // Draw faint guide lines between all nodes
            for (i in 0 until nodes.size - 1) {
                val start = nodes[i]
                val end = nodes[i + 1]
                drawLine(
                    color = Color.White.copy(alpha = 0.15f),
                    start = Offset(start.xRatio * width, start.yRatio * height),
                    end = Offset(end.xRatio * width, end.yRatio * height),
                    strokeWidth = 1.5f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )
            }

            // Draw Nodes
            nodes.forEach { node ->
                val nx = node.xRatio * width
                val ny = node.yRatio * height
                val isUnlocked = connectedNodeIds.contains(node.id)

                val color = if (isUnlocked) PinkAccent else IndigoAccent
                val radius = if (isUnlocked) 14f * glowAnim else 8f

                // Outer glow
                drawCircle(
                    color = color.copy(alpha = if (isUnlocked) 0.35f * glowAnim else 0.15f),
                    radius = radius * 2.2f,
                    center = Offset(nx, ny)
                )

                // Inner core
                drawCircle(
                    color = if (isUnlocked) Color.White else color,
                    radius = radius,
                    center = Offset(nx, ny)
                )
            }
        }
    }
}
