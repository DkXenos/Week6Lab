package com.jason.week6lab.soal2.dummydata
import com.jason.week6lab.soal2.model.User

object ProfileData {
    val users = arrayListOf(
        User(
            username = "Jason Tio",
            height = 165,
            bodyweight = 70.0,
            age = 18,
            workoutAmount = emptyList(),
            friendsAmount = emptyList(),
        )
    )
}