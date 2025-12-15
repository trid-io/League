package io.trid.league.data.network

import io.trid.league.data.model.ChampionResponseData

interface ApiService {
    suspend fun getChampionList(
        version: String,
        language: String,
    ): ChampionResponseData

    suspend fun getChampion(
        id: String,
        version: String,
        language: String
    ): ChampionResponseData
}