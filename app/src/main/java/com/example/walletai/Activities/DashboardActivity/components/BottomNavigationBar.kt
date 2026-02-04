package com.example.walletai.Activities.DashboardActivity.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import com.example.walletai.R

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = colorResource(id = R.color.lightBlue)
    ) {
        NavigationBarItem(
            icon = { Icon(painter = painterResource(id = R.drawable.wallet), contentDescription = "Wallet") },
            label = { Text("Wallet") },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(painter = painterResource(id = R.drawable.market), contentDescription = "Market") },
            label = { Text("Market") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(painter = painterResource(id = R.drawable.trade), contentDescription = "Trade") },
            label = { Text("Trade") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(painter = painterResource(id = R.drawable.futures), contentDescription = "Futures") },
            label = { Text("Futures") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(painter = painterResource(id = R.drawable.profile), contentDescription = "Profile") },
            label = { Text("Profile") },
            selected = false,
            onClick = { }
        )
    }
}