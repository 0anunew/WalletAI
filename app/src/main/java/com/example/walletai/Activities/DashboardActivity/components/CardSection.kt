package com.example.walletai.Activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.walletai.R

@Composable
fun CardSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .padding(16.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.card),
            contentDescription = "Card Background",
            modifier = Modifier.fillMaxSize()
        )
        Image(
            painter = painterResource(id = R.drawable.sim),
            contentDescription = "SIM Chip",
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp)
                .size(50.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.visa),
            contentDescription = "Visa Logo",
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp)
                .size(48.dp)
        )
        Text(
            text = "1234 5678 9012 3456",
            color = Color.White,
            fontSize = 22.sp,
            modifier = Modifier.align(Alignment.CenterStart).padding(start = 20.dp)
        )
        Text(
            text = "03/07",
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.align(Alignment.CenterEnd).padding(end = 20.dp)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White.copy(alpha = 0.5f))
                .padding(16.dp)
        ) {
            Text(
                text = "$23,451.58",
                color = Color.Black,
                fontSize = 24.sp,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Preview
@Composable
fun Preview(){
    CardSection()
}