package com.jason.week6lab.soal2.model

import androidx.compose.ui.graphics.vector.ImageVector

data class Workout (
    val icon: ImageVector,
    val name: String,
    val description: String,
    val calories : Int,
    val isWorkoutAdded : Boolean = false,
)