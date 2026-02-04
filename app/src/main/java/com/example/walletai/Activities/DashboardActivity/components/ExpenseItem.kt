package com.example.walletai.Activities.DashboardActivity.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.walletai.Domain.ExpenseDomain
import com.example.walletai.R

@Composable
fun ExpenseItem(item: ExpenseDomain) {
    val context = LocalContext.current
    val resourceId = context.resources.getIdentifier(item.pic, "drawable", context.packageName)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .padding(vertical = 4.dp)
            .background(Color.White)
            .border(1.dp, Color.Gray, RoundedCornerShape(10.dp))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(colorResource(id = R.color.lightBlue)),
            contentAlignment = Alignment.Center
        ) {
            Icon(painter = painterResource(id = resourceId), contentDescription = item.title)
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(text = item.title)
            Text(text = item.time)
        }
        Spacer(modifier = Modifier.weight(1f))
        Text(text = "$${item.price}")
    }
}