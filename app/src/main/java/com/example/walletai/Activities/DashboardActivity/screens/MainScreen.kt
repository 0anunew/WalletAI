package com.example.walletai.Activities.DashboardActivity.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.walletai.Activities.DashboardActivity.components.*
import com.example.walletai.Domain.ExpenseDomain

@Composable
fun MainScreen(expenses: List<ExpenseDomain>) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 56.dp) // Adjust this value based on the actual height of the bottom navigation bar
        ) {
            item {
                HeaderSection()
            }
            item {
                CardSection()
            }
            item {
                ActionButtonRow()
            }
            items(expenses) { expense ->
                ExpenseItem(item = expense)
            }
        }
        Box(modifier = Modifier.align(Alignment.BottomCenter)){
            BottomNavigationBar()
        }
    }
}