package com.jason.week6lab.soal2.dummydata

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import com.jason.week6lab.soal2.model.Icon



object IconsCategory {
    val iconsCatetory =  listOf(
        Icon("fire", Icons.Default.LocalFireDepartment),
        Icon("heart", Icons.Default.Favorite),
        Icon("bolt", Icons.Default.Bolt),
        Icon("person", Icons.Default.DirectionsRun),
        Icon("run", Icons.Default.FitnessCenter)
    )
}