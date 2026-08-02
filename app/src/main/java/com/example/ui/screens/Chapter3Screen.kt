package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.HeaderBar
import com.example.ui.components.LockPatternPuzzle
import com.example.ui.components.SecretMemoryNote
import com.example.ui.theme.PinkAccent
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

@Composable
fun Chapter3Screen(
    secretNotes: List<SecretMemoryNote>,
    unlockedNoteIds: Set<Int>,
    onNoteUnlocked: (Int) -> Unit,
    onNextChapter: () -> Unit,
    onJournalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        HeaderBar(
            chapterTitle = "CAPÍTULO 03",
            subtitle = "Segredos do Coração",
            onJournalClick = onJournalClick
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LockPatternPuzzle(
                secretNotes = secretNotes,
                unlockedNoteIds = unlockedNoteIds,
                onNoteUnlocked = onNoteUnlocked
            )
        }

        val allUnlocked = unlockedNoteIds.size >= secretNotes.size

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            Button(
                onClick = onNextChapter,
                enabled = allUnlocked,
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
                        text = if (allUnlocked) "CAPÍTULO 04: O TEMPO" else "ABRA OS SEGREDOS (${unlockedNoteIds.size}/${secretNotes.size})",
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
