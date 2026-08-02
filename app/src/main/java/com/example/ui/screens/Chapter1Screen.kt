package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ConstellationCanvas
import com.example.ui.components.HeaderBar
import com.example.ui.components.StarNode
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

@Composable
fun Chapter1Screen(
    nodes: List<StarNode>,
    connectedNodeIds: Set<Int>,
    onNodeClick: (Int) -> Unit,
    onNextChapter: () -> Unit,
    onJournalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedNode by remember { mutableStateOf<StarNode?>(nodes.firstOrNull()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding()
    ) {
        HeaderBar(
            chapterTitle = "CAPÍTULO 01",
            subtitle = "A Origem das Estrelas",
            onJournalClick = onJournalClick
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            ConstellationCanvas(
                nodes = nodes,
                connectedNodeIds = connectedNodeIds,
                onNodeSelected = { node ->
                    onNodeClick(node.id)
                    selectedNode = node
                }
            )

            // Instruction overlay
            Text(
                text = "Toque em cada estrela para reescrever o nosso começo",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 16.dp)
            )
        }

        // Active node memory detail card
        selectedNode?.let { node ->
            val isConnected = connectedNodeIds.contains(node.id)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF141420))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = node.label,
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 20.sp,
                            color = TextLight
                        )
                        Text(
                            text = node.dateText,
                            style = MaterialTheme.typography.labelSmall,
                            color = IndigoAccent
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = node.detailText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextMuted
                    )
                }
            }
        }

        // Bottom Navigation Action
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            val allConnected = connectedNodeIds.size >= nodes.size

            Button(
                onClick = onNextChapter,
                enabled = allConnected,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PinkAccent,
                    contentColor = TextLight,
                    disabledContainerColor = Color.White.copy(alpha = 0.1f),
                    disabledContentColor = TextMuted
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (allConnected) "CAPÍTULO 02: SINTONIA" else "CONECTE AS ESTRELAS (${connectedNodeIds.size}/${nodes.size})",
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
