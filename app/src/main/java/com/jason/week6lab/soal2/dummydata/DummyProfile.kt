package com.jason.week6lab.soal2.dummydata
import com.jason.week6lab.soal2.model.User
import com.jason.week6lab.soal2.model.Workout

object DummyProfile {
    val users = arrayListOf(
        User(
            username = "Bryan",
            height = 170,
            bodyweight = 71.0,
            age = 19,
            workoutAmount = emptyList(),
            friendsAmount = emptyList(),
            isFriend = false,
        ),
        User(
            username = "Obie",
            height = 171,
            bodyweight = 72.0,
            age = 20,
            workoutAmount = emptyList(),
            friendsAmount = emptyList(),
            isFriend = false,
            ),
        User(
            username = "Nicho",
            height = 172,
            bodyweight = 73.0,
            age = 21,
            workoutAmount = emptyList(),
            friendsAmount = emptyList(),
            isFriend = false,
            ),
        User(
            username = "Evan",
            height = 173,
            bodyweight = 74.0,
            age = 22,
            workoutAmount = emptyList(),
            friendsAmount = emptyList(),
            isFriend = false,
            ),
    )
}