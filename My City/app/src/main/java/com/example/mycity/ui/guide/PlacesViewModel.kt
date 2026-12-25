package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.LocalPlacesDataSource
import com.example.mycity.model.PlaceCategory
import com.example.mycity.model.PlaceItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PlacesUiState(
    val currentCategory: PlaceCategory = PlaceCategory.RESTAURANTS,
    val selectedPlace: PlaceItem = LocalPlacesDataSource.placesFor(PlaceCategory.RESTAURANTS).first()
)

class PlacesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PlacesUiState())
    val uiState: StateFlow<PlacesUiState> = _uiState.asStateFlow()

    fun chooseCategory(category: PlaceCategory) {
        val defaultPlace = LocalPlacesDataSource.placesFor(category).first()
        _uiState.update {
            it.copy(
                currentCategory = category,
                selectedPlace = defaultPlace
            )
        }
    }

    fun choosePlace(place: PlaceItem) {
        _uiState.update { it.copy(selectedPlace = place) }
    }
}
