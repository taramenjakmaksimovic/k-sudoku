package com.example.k_sudoku.domain.model

enum class SudokuDifficulty(val hints: Int, val maxHintsAllowed: Int) {
    EASY(45, 1),
    INTERMEDIATE(35, 3),
    HARD(29, 5)
}