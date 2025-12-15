package io.trid.league.ui.features.championlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.trid.league.data.model.UiState
import io.trid.league.domain.usecase.GetChampionList
import io.trid.league.domain.usecase.GetChampionList.Companion.invoke
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChampionListViewModel @Inject constructor(
    val getChampionList: GetChampionList,
) : ViewModel() {
    private val _state = MutableStateFlow(ChampionListState(listState = UiState.Loading))
    val state: StateFlow<ChampionListState> = _state.asStateFlow()

    init {
        getList()
    }

    private fun getList() {
        viewModelScope.launch {
            _state.update {
                it.copy(listState = UiState.Loading)
            }
            getChampionList()
                .onSuccess { list ->
                    _state.update {
                        it.copy(
                            listState = UiState.Success(list)
                        )
                    }
                }
                .onFailure { throwable ->
                    _state.update {
                        it.copy(
                            listState = UiState.Failure(throwable)
                        )
                    }
                }
        }
    }

    fun onRefresh() {
        getList()
    }
}