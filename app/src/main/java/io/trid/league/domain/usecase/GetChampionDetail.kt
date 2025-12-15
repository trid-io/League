package io.trid.league.domain.usecase

import io.trid.league.ui.model.Champion

fun interface GetChampionDetail {
    suspend fun getChampionDetail(id: String): Result<Champion>

    companion object {
        suspend operator fun GetChampionDetail.invoke(id: String) = getChampionDetail(id)
    }
}