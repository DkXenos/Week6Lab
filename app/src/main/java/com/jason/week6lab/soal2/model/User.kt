package com.jason.week6lab.soal2.model

data class User (
    val username: String,
    val height: Int,
    val bodyweight: Double,
    val age: Int,
    val friendsAmount: List<User>,
    val workoutAmount: List<Workout>,
    val isFriend: Boolean = false
)