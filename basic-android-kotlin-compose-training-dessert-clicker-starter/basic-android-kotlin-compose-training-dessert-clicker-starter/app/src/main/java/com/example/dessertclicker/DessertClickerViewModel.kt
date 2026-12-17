package com.example.dessertclicker

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DessertClickerViewModel(
    private val desserts: List<Dessert> = Datasource.dessertList
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        DessertClickerUiState(
            revenue = 0,
            dessertsSold = 0,
            currentDessertIndex = 0,
            currentDessertImageId = desserts.first().imageId,
            currentDessertPrice = desserts.first().price,
        )
    )
    val uiState: StateFlow<DessertClickerUiState> = _uiState.asStateFlow()

    fun onDessertClicked() {
        val state = _uiState.value
        val newRevenue = state.revenue + state.currentDessertPrice
        val newSold = state.dessertsSold + 1

        val dessertToShow = determineDessertToShow(desserts, newSold)
        val newIndex = desserts.indexOf(dessertToShow)

        _uiState.value = state.copy(
            revenue = newRevenue,
            dessertsSold = newSold,
            currentDessertIndex = newIndex,
            currentDessertImageId = dessertToShow.imageId,
            currentDessertPrice = dessertToShow.price,
        )
    }
}