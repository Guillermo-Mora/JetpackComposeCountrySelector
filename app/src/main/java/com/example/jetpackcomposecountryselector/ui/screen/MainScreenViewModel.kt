package com.example.jetpackcomposecountryselector.ui.screen

import androidx.lifecycle.ViewModel
import com.example.jetpackcomposecountryselector.ui.components.Country
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainScreenViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun setCountry(country: Country?) {
        _uiState.update { state ->
            state.copy(
                country = country
            )
        }
    }
}