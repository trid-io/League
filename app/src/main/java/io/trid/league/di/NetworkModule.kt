package io.trid.league.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.trid.league.data.network.ApiService
import io.trid.league.data.network.ApiServiceImpl
import io.trid.league.data.network.KtorClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ApiServiceModule {

    @Binds
    abstract fun bindApiService(apiServiceImpl: ApiServiceImpl): ApiService
}


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    fun provideHttpClient(): HttpClient = KtorClient.client
}