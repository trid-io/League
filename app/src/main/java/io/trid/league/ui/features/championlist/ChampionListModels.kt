package io.trid.league.ui.features.championlist

import io.trid.league.data.model.UiState
import io.trid.league.ui.model.Champion


data class ChampionListState(
    val listState: UiState<List<Champion>>,
)

