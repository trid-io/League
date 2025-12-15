package io.trid.league.domain.repository

import io.trid.league.data.network.ApiService
import io.trid.league.domain.mappers.toChampion
import io.trid.league.domain.mappers.toChampionList
import io.trid.league.domain.usecase.GetChampionDetail
import io.trid.league.domain.usecase.GetChampionList
import io.trid.league.ui.model.Champion
import javax.inject.Inject

class ChampionRepository @Inject constructor(val apiService: ApiService) : GetChampionList,
    GetChampionDetail {
    // TODO: get value from user's preference
    val version = "15.24.1"
    val language = "en_US"

    override suspend fun getChampionList(): Result<List<Champion>> {
        return try {
            val list = apiService.getChampionList(
                version = version,
                language = language,
            ).toChampionList()
            Result.success(list)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getChampionDetail(id: String): Result<Champion> {
        return try {
            val list = apiService.getChampion(
                id = id,
                version = version,
                language = language,
            ).toChampion()
            Result.success(list)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}