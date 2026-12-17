package com.example.artspaceapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ArtSpaceViewModel : ViewModel() {

    // Приватный изменяемый поток — единственный источник истины (SSOT)
    private val _uiState = MutableStateFlow(ArtSpaceUiState())
    // Публичный неизменяемый поток для UI
    val uiState: StateFlow<ArtSpaceUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = stateForArtwork(0)
    }

    fun nextArtwork() {
        val current = _uiState.value.currentArtwork
        if (current < _uiState.value.totalArtworks - 1) {
            _uiState.value = stateForArtwork(current + 1)
        }
    }

    fun previousArtwork() {
        val current = _uiState.value.currentArtwork
        if (current > 0) {
            _uiState.value = stateForArtwork(current - 1)
        }
    }

    // Единственное место, где формируется состояние для конкретного индекса
    private fun stateForArtwork(index: Int): ArtSpaceUiState = when (index) {
        0 -> ArtSpaceUiState(
            currentArtwork = 0,
            imageRes = R.drawable.art1,
            titleRes = R.string.art1_title,
            artistRes = R.string.art1_artist,
            yearRes = R.string.art1_year,
        )
        1 -> ArtSpaceUiState(
            currentArtwork = 1,
            imageRes = R.drawable.art2,
            titleRes = R.string.art2_title,
            artistRes = R.string.art2_artist,
            yearRes = R.string.art2_year,
        )
        else -> ArtSpaceUiState(
            currentArtwork = 2,
            imageRes = R.drawable.art3,
            titleRes = R.string.art3_title,
            artistRes = R.string.art3_artist,
            yearRes = R.string.art3_year,
        )
    }
}