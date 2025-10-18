package com.jason.week6lab.soal2.view.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jason.week6lab.soal2.model.User
import com.jason.week6lab.soal2.viewmodel.Soal2Viewmodel


@Composable
fun FriendCardView(
    user: User,
    viewModel: Soal2Viewmodel = viewModel()

) {

    val displayName = viewModel.getDisplayName(user)
    Card(
        modifier = Modifier
            .padding(16.dp)
        ,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F7FB))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = "Search by voice",
                tint = Color(0xFFADE3F2),
                modifier = Modifier.size(100.dp)
            )
            Spacer(

                modifier = Modifier
                    .size(6.dp)
            )
            Text(
                text = displayName,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            )
            Text(
                text = "${user.age} years old",
                style = MaterialTheme.typography.titleMedium.copy(),
                color = Color(0xFFA2A9AF),
                fontSize = 12.sp,
            )
            Button(
                onClick = { viewModel.toggleIsFriend(user) },
                modifier = Modifier
                    .padding(16.dp)
                    .size(120.dp, 40.dp)
                ,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (user.isFriend) Color.Gray else Color(0xFF57BDE4)
                ),

                ) {
                Text(
                    text = if (user.isFriend) "Added" else "Add Friend",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FriendCardPreview() {
    FriendCardView(user = DummyProfile.users[0])
}