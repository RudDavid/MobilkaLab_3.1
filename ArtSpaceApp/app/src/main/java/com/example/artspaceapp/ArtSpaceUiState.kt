package com.example.artspaceapp

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class ArtSpaceUiState(
    val currentArtwork: Int = 0,
    val totalArtworks: Int = 3,
    @DrawableRes val imageRes: Int = R.drawable.art1,
    @StringRes val titleRes: Int = R.string.art1_title,
    @StringRes val artistRes: Int = R.string.art1_artist,
    @StringRes val yearRes: Int = R.string.art1_year,
) {
    val canGoPrevious: Boolean get() = currentArtwork > 0
    val canGoNext: Boolean get() = currentArtwork < totalArtworks - 1
}