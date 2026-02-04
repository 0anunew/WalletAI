package com.example.walletai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.walletai.Activities.DashboardActivity.screens.MainScreen
import com.example.walletai.Repository.MainRepository
import com.example.walletai.ViewModel.MainViewModel
import com.example.walletai.ViewModel.MainViewModelFactory
import com.example.walletai.ui.theme.WalletAITheme

class MainActivity : ComponentActivity() {

    private val mainRepository = MainRepository()
    private val mainViewModel: MainViewModel by viewModels { MainViewModelFactory(mainRepository) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WalletAITheme {
                MainScreen(expenses = mainViewModel.loadData())
            }
        }
    }
}