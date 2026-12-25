package com.example.rickandmorty.data

import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.CharactersPageResponse
import com.example.rickandmorty.model.EpisodeDto

interface CharactersRepository {
    suspend fun getCharactersPage(page: Int): CharactersPageResponse
    suspend fun getCharacterDetails(id: Int): CharacterDto
    suspend fun getEpisodes(episodeUrls: List<String>): List<EpisodeDto>
}

class NetworkCharactersRepository(
    private val api: RickAndMortyApi
) : CharactersRepository {

    override suspend fun getCharactersPage(page: Int): CharactersPageResponse =
        api.getCharacters(page = page)

    override suspend fun getCharacterDetails(id: Int): CharacterDto =
        api.getCharacterById(id = id)

    override suspend fun getEpisodes(episodeUrls: List<String>): List<EpisodeDto> {
        val ids = episodeUrls
            .mapNotNull { it.substringAfterLast("/").toIntOrNull() }
            .distinct()
        if (ids.isEmpty()) return emptyList()

        return if (ids.size == 1) {
            listOf(api.getEpisodeById(ids.first()))
        } else {
            api.getEpisodesByIds(ids.joinToString(","))
        }
    }
}
