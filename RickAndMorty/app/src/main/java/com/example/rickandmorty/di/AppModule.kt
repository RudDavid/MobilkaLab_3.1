package com.example.rickandmorty.di

import com.example.rickandmorty.data.CharactersRepository
import com.example.rickandmorty.data.NetworkCharactersRepository
import com.example.rickandmorty.data.RickAndMortyApi
import com.example.rickandmorty.ui.characters.CharactersViewModel
import com.example.rickandmorty.ui.detail.CharacterDetailViewModel
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

private const val BASE_URL = "https://rickandmortyapi.com/api/"

val appModule = module {
    single {
        Json {
            ignoreUnknownKeys = true
        }
    }

    single {
        val json: Json = get()
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    single<RickAndMortyApi> {
        get<Retrofit>().create(RickAndMortyApi::class.java)
    }

    single<CharactersRepository> {
        NetworkCharactersRepository(api = get())
    }

    viewModel { CharactersViewModel(repository = get()) }
    viewModel { (characterId: Int) ->
        CharacterDetailViewModel(
            characterId = characterId,
            repository = get()
        )
    }
}
