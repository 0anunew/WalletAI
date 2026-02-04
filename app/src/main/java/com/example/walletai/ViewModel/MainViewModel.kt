package com.example.walletai.ViewModel

import androidx.lifecycle.ViewModel
import com.example.walletai.Repository.MainRepository

class MainViewModel(private val repository: MainRepository) : ViewModel() {
    fun loadData() = repository.items
}