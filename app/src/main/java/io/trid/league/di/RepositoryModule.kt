package io.trid.league.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.trid.league.domain.repository.ChampionRepository
import io.trid.league.domain.usecase.GetChampionDetail
import io.trid.league.domain.usecase.GetChampionList


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindGetChampionList(championRepository: ChampionRepository) : GetChampionList

    @Binds
    abstract fun bindGetChampionDetail(championRepository: ChampionRepository) : GetChampionDetail
}