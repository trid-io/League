package io.trid.league.domain.mappers

import io.trid.league.data.model.ChampionResponseData
import io.trid.league.ui.model.Champion

fun ChampionResponseData.toChampionList(): List<Champion> {
    return data?.values?.map { championData ->
        Champion(
            id = championData.id!!,
            name = championData.name!!,
            imageUrl = "https://ddragon.leagueoflegends.com/cdn/${this.version}/img/champion/${championData.image!!.full}"
        )
    } ?: throw IllegalArgumentException("Champion list is missing")
}

fun ChampionResponseData.toChampion(): Champion {
    return data?.values?.first()?.let { championData ->
        Champion(
            id = championData.id!!,
            name = championData.name!!,
            imageUrl = "https://ddragon.leagueoflegends.com/cdn/${this.version}/img/champion/${championData.image!!.full}"
        )
    } ?: throw IllegalArgumentException("Champion data is missing")
}