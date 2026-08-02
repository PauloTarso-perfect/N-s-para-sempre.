package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.IndigoAccent
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

data class SecretMemoryNote(
    val id: Int,
    val title: String,
    val secretContent: String,
    val iconName: String = "Star"
)

@Composable
fun LockPatternPuzzle(
    secretNotes: List<SecretMemoryNote>,
    unlockedNoteIds: Set<Int>,
    onNoteUnlocked: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    var selectedNoteForDialog by remember { mutableStateOf<SecretMemoryNote?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Constelação dos Segredos",
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontSize = 22.sp,
            color = TextLight,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Toque em um mistério para revelá-lo com a chave do nosso amor.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))

        secretNotes.forEach { note ->
            val isUnlocked = unlockedNoteIds.contains(note.id)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(
                        1.dp,
                        if (isUnlocked) PinkAccent.copy(alpha = 0.5f) else Color.White.copy(alpha = 0.12f),
                        RoundedCornerShape(20.dp)
                    )
                    .clickable {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        if (!isUnlocked) {
                            onNoteUnlocked(note.id)
                        }
                        selectedNoteForDialog = note
                    },
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.05f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isUnlocked) Brush.linearGradient(listOf(IndigoAccent, PinkAccent))
                                    else Brush.linearGradient(listOf(Color.White.copy(alpha = 0.1f), Color.White.copy(alpha = 0.05f)))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isUnlocked) Icons.Default.LockOpen else Icons.Default.Lock,
                                contentDescription = "Lock",
                                tint = if (isUnlocked) TextLight else TextMuted,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = if (isUnlocked) note.title else "Segredo Protegido #${note.id}",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextLight
                            )
                            Text(
                                text = if (isUnlocked) "Toque para reller a memória" else "Toque para abrir a chave cósmica",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                        }
                    }

                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = if (isUnlocked) PinkAccent else Color.Gray.copy(alpha = 0.4f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }

    selectedNoteForDialog?.let { note ->
        val isUnlocked = unlockedNoteIds.contains(note.id)
        AlertDialog(
            onDismissRequest = { selectedNoteForDialog = null },
            confirmButton = {
                TextButton(onClick = { selectedNoteForDialog = null }) {
                    Text("Fechar", color = PinkAccent)
                }
            },
            title = {
                Text(
                    text = if (isUnlocked) note.title else "Segredo #${note.id}",
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    color = TextLight
                )
            },
            text = {
                Text(
                    text = if (isUnlocked) note.secretContent else "Este segredo foi desbloqueado e guardado no nosso infinito!",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextLight.copy(alpha = 0.9f)
                )
            },
            containerColor = Color(0xFF161622),
            shape = RoundedCornerShape(24.dp)
        )
    }
}
