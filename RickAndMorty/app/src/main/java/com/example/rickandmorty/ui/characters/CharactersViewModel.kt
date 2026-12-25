package com.example.rickandmorty.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.CharactersRepository
import com.example.rickandmorty.model.CharacterDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

data class CharactersUiState(
    val characters: List<CharacterDto> = emptyList(),
    val currentPage: Int = 1,
    val hasMorePages: Boolean = true,
    val isInitialLoading: Boolean = false,
    val isAppending: Boolean = false,
    val errorMessage: String? = null
)

class CharactersViewModel(
    private val repository: CharactersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharactersUiState(isInitialLoading = true))
    val uiState: StateFlow<CharactersUiState> = _uiState.asStateFlow()

    init {
        loadNextPage()
    }

    fun retry() {
        _uiState.update {
            it.copy(
                characters = emptyList(),
                currentPage = 1,
                hasMorePages = true,
                errorMessage = null,
                isInitialLoading = true
            )
        }
        loadNextPage()
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (state.isAppending || !state.hasMorePages) return

        val pageToLoad = if (state.characters.isEmpty()) 1 else state.currentPage + 1

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isInitialLoading = it.characters.isEmpty(),
                    isAppending = it.characters.isNotEmpty(),
                    errorMessage = null
                )
            }

            try {
                val response = repository.getCharactersPage(pageToLoad)
                _uiState.update { current ->
                    val merged = (current.characters + response.results).distinctBy { it.id }
                    current.copy(
                        characters = merged,
                        currentPage = pageToLoad,
                        hasMorePages = response.info.next != null,
                        isInitialLoading = false,
                        isAppending = false,
                        errorMessage = null
                    )
                }
            } catch (e: IOException) {
                _uiState.update {
                    it.copy(
                        isInitialLoading = false,
                        isAppending = false,
                        errorMessage = "Нет подключения к сети"
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isInitialLoading = false,
                        isAppending = false,
                        errorMessage = e.localizedMessage ?: "Ошибка загрузки"
                    )
                }
            }
        }
    }
}
