package io.trid.league.domain.usecase

import io.trid.league.ui.model.Champion

fun interface GetChampionList {
    suspend fun getChampionList() : Result<List<Champion>>

    companion object {
        suspend operator fun GetChampionList.invoke() = getChampionList()
    }
}