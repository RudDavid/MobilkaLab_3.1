package com.example.rickandmorty.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.CharactersRepository
import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.EpisodeDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CharacterDetailUiState(
    val character: CharacterDto? = null,
    val episodes: List<EpisodeDto> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class CharacterDetailViewModel(
    private val characterId: Int,
    private val repository: CharactersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterDetailUiState())
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    init {
        loadDetails()
    }

    fun loadDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val character = repository.getCharacterDetails(characterId)
                val episodes = repository.getEpisodes(character.episode)
                _uiState.update {
                    it.copy(
                        character = character,
                        episodes = episodes,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.localizedMessage ?: "Не удалось загрузить персонажа"
                    )
                }
            }
        }
    }
}
