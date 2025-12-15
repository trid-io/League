package io.trid.league.data.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.URLProtocol
import io.ktor.http.appendPathSegments
import io.trid.league.data.model.ChampionResponseData
import javax.inject.Inject

private const val HOST = "ddragon.leagueoflegends.com"

class ApiServiceImpl @Inject constructor(private val client: HttpClient) : ApiService {
    override suspend fun getChampionList(
        version: String,
        language: String,
    ): ChampionResponseData =
        client.get {
            // Sample: https://ddragon.leagueoflegends.com/cdn/15.24.1/data/en_US/champion.json
            url {
                protocol = URLProtocol.HTTPS
                host = HOST
                appendPathSegments("cdn", version, "data", language, "champion.json")
            }
        }.body()

    override suspend fun getChampion(
        id: String,
        version: String,
        language: String,
    ): ChampionResponseData =
        client.get {
            // Sample: https://ddragon.leagueoflegends.com/cdn/15.24.1/data/en_US/Aatrox.json
            url {
                protocol = URLProtocol.HTTPS
                host = HOST
                appendPathSegments("cdn", version, "data", language, "$id.json")
            }
        }.body()
}