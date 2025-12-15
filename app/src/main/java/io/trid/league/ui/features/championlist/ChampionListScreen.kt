package io.trid.league.ui.features.championlist

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import io.trid.league.data.model.UiState
import io.trid.league.data.model.isLoading
import io.trid.league.data.model.onFailure
import io.trid.league.data.model.onLoading
import io.trid.league.data.model.onSuccess
import io.trid.league.ui.model.Champion
import io.trid.league.ui.model.fakeChampionList

@Composable
fun ChampionListScreen(viewModel: ChampionListViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle(ChampionListState(listState = UiState.Loading))

    ChampionListContent(
        state,
        viewModel::onRefresh,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChampionListContent(
    state: ChampionListState,
    onRefresh: () -> Unit,
) {
    val pullRefreshState = rememberPullToRefreshState()

    Scaffold { paddingValue ->
        state.listState
            .onLoading {
                Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
            }
            .onSuccess { list ->
                PullToRefreshBox(
                    state = pullRefreshState,
                    modifier = Modifier.fillMaxSize(),
                    isRefreshing = state.listState.isLoading(),
                    onRefresh = onRefresh,
                ) {
                    LazyVerticalGrid(
                        modifier = Modifier.padding(paddingValue),
                        columns = GridCells.Fixed(4),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        val sections = list.groupBy { champion ->
                            champion.name.first()
                        }

                        sections.forEach { (section, champions) ->
                            stickyHeader(
                                key = section,
                            ) {
                                Text(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.secondary)
                                        .padding(8.dp),
                                    text = section.toString(),
                                )
                            }

                            items(
                                items = champions,
                                key = { champion ->
                                    champion.id
                                }
                            ) { champion ->
                                Spacer(modifier = Modifier.height(8.dp))
                                ChampionItem(champion)
                            }
                        }
                    }
                }
            }
            .onFailure { throwable ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "Something went wrong",
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            }
    }
}

@Composable
private fun ChampionItem(champion: Champion) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(15.dp),
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = champion.imageUrl,
            contentDescription = null,
        )
        Text(
            text = champion.name,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Preview
@Composable
private fun Preview_ChampionListContent_Success() {
    ChampionListContent(
        state = ChampionListState(
            listState = UiState.Success(fakeChampionList)
        ),
        onRefresh = {},
    )
}

@Preview
@Composable
private fun Preview_ChampionListContent_Loading() {
    ChampionListContent(
        state = ChampionListState(listState = UiState.Loading),
        onRefresh = {},
    )
}

@Preview
@Composable
private fun Preview_ChampionListContent_Failure() {
    ChampionListContent(
        state = ChampionListState(listState = UiState.Failure(Throwable())),
        onRefresh = {},
    )
}

@Preview(showBackground = true)
@Composable
private fun Preview_ChampionItem() {
    ChampionItem(
        Champion(
            id = "1",
            name = "Aatrox",
            imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Aatrox.png",
        )
    )
}
