package com.example.walletai.Activities.DashboardActivity.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.walletai.R

@Composable
fun ActionButtonRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        ActionButton(imageRes = R.drawable.btn_1, text = "Deposite")
        ActionButton(imageRes = R.drawable.btn_2, text = "Withdraw")
        ActionButton(imageRes = R.drawable.btn_3, text = "Add Card")
        ActionButton(imageRes = R.drawable.btn_4, text = "View all")
    }
}

@Composable
fun ActionButton(imageRes: Int, text: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(colorResource(id = R.color.lightBlue))
            .padding(8.dp)
    ) {
        Icon(painter = painterResource(id = imageRes), contentDescription = text)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = text)
    }
}