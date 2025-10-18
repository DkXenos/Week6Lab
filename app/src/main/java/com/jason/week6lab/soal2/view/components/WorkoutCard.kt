package com.jason.week6lab.soal2.view.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.RemoveCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jason.week6lab.soal2.model.Workout
import com.jason.week6lab.soal2.viewmodel.Soal2Viewmodel

@Composable
fun WorkoutCardView(
    workout: Workout,
    viewModel: Soal2Viewmodel = viewModel()
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEDF9EF))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                workout.icon,
                contentDescription = "Workout Icon",
                tint = Color.Black,
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        color = Color(0xFFBCE6C2),
                        shape = RoundedCornerShape(100.dp)
                    )
                    .padding(8.dp)
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .weight(1f)
            ) {
                Text(
                    text = workout.description,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = workout.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFA3A9A7),
                    fontSize = 12.sp,
                )
            }
            IconButton(onClick = { viewModel.tog(workout) }) {
                Icon(
                    imageVector = if (workout.isWorkoutAdded) Icons.Default.RemoveCircle else Icons.Default.AddCircle,
                    contentDescription = if (workout.isWorkoutAdded) "Remove Workout" else "Add Workout",
                    tint = if (workout.isWorkoutAdded) Color.Red else Color.Blue,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

