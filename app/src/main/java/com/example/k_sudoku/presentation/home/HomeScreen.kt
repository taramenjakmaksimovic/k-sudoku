package com.example.k_sudoku.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.k_sudoku.domain.model.SudokuDifficulty
import com.example.k_sudoku.ui.theme.lightPurple
import com.example.k_sudoku.ui.theme.myPurple
import com.example.k_sudoku.ui.theme.pastelPurple

@Composable
fun HomeScreen(
    onNewGame: (SudokuDifficulty) -> Unit,
    onExit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sudoku",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = myPurple
        )

        Text(
            text = "Train your brain daily",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
        )

        ElevatedCard(
            colors = CardDefaults.elevatedCardColors(
                containerColor = pastelPurple
            ),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Select difficulty",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                SudokuDifficulty.entries.forEach { difficulty ->
                    val label = when (difficulty) {
                        SudokuDifficulty.EASY -> "Easy"
                        SudokuDifficulty.INTERMEDIATE -> "Intermediate"
                        SudokuDifficulty.HARD -> "Hard"
                    }

                    Button(
                        onClick = { onNewGame(difficulty) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = myPurple,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = label,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = onExit,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(2.dp,lightPurple),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = myPurple
            ),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(52.dp)
        ) {
            Text(
                text = "Exit game",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}