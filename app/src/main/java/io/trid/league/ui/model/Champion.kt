package io.trid.league.ui.model

data class Champion(
    val id: String,
    val name: String,
    val imageUrl: String,
)

val fakeChampionList = listOf(
    Champion(
        id = "1",
        name = "Aatrox",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Aatrox.png",
    ),
    Champion(
        id = "2",
        name = "Ahri",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Ahri.png",
    ),
    Champion(
        id = "3",
        name = "Akali",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Akali.png",
    ),
    Champion(
        id = "4",
        name = "Akshan",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Akshan.png",
    ),
    Champion(
        id = "5",
        name = "Alistar",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Alistar.png",
    ),
    Champion(
        id = "6",
        name = "Ambessa",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Ambessa.png",
    ),
    Champion(
        id = "7",
        name = "Bard",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Bard.png",
    ),
    Champion(
        id = "8",
        name = "Belveth",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Belveth.png",
    ),
    Champion(
        id = "9",
        name = "Corki",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Corki.png",
    ),
    Champion(
        id = "10",
        name = "Darius",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/Darius.png",
    ),
    Champion(
        id = "11",
        name = "Dr. Mundo",
        imageUrl = "https://ddragon.leagueoflegends.com/cdn/15.24.1/img/champion/DrMundo.png",
    ),
)