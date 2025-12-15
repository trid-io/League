package io.trid.league.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ChampionResponseData(
    val type: String? = null,
    val format: String? = null,
    val version: String? = null,
    val data: Map<String, ChampionData>? = null
)

@Serializable
data class ChampionData(
    val id: String? = null,
    val key: String? = null,
    val name: String? = null,
    val title: String? = null,
    val blurb: String? = null,
    val info: InfoData? = null,
    val image: ImageData? = null,
    val tags: List<String>? = null,
    val partype: String? = null,
    val stats: StatsData? = null,
    // Additional fields for detailed champion data
    val version: String? = null,
    val lore: String? = null,
    val skins: List<SkinData>? = null,
    val allytips: List<String>? = null,
    val enemytips: List<String>? = null,
    val spells: List<SpellData>? = null,
    val passive: PassiveData? = null,
    val recommended: List<String>? = null
)

@Serializable
data class InfoData(
    val attack: Double? = null,
    val defense: Double? = null,
    val magic: Double? = null,
    val difficulty: Double? = null
)

@Serializable
data class ImageData(
    val full: String? = null,
    val sprite: String? = null,
    val group: String? = null,
    val x: Double? = null,
    val y: Double? = null,
    val w: Double? = null,
    val h: Double? = null
)

@Serializable
data class StatsData(
    val hp: Double? = null,
    val hpperlevel: Double? = null,
    val mp: Double? = null,
    val mpperlevel: Double? = null,
    val movespeed: Double? = null,
    val armor: Double? = null,
    val armorperlevel: Double? = null,
    val spellblock: Double? = null,
    val spellblockperlevel: Double? = null,
    val attackrange: Double? = null,
    val hpregen: Double? = null,
    val hpregenperlevel: Double? = null,
    val mpregen: Double? = null,
    val mpregenperlevel: Double? = null,
    val crit: Double? = null,
    val critperlevel: Double? = null,
    val attackdamage: Double? = null,
    val attackdamageperlevel: Double? = null,
    val attackspeed: Double? = null,
    val attackspeedperlevel: Double? = null
)

@Serializable
data class SkinData(
    val id: String? = null,
    val num: Double? = null,
    val name: String? = null,
    val chromas: Boolean? = null
)

@Serializable
data class SpellData(
    val id: String? = null,
    val name: String? = null,
    val description: String? = null,
    val tooltip: String? = null,
    val leveltip: LevelTipData? = null,
    val maxrank: Double? = null,
    val cooldown: List<Int>? = null,
    val cooldownBurn: String? = null,
    val cost: List<Int>? = null,
    val costBurn: String? = null,
    val effect: List<List<Double>?>? = null,
    val effectBurn: List<String>? = null,
    val vars: List<String>? = null,
    val costType: String? = null,
    val maxammo: String? = null,
    val range: List<Int>? = null,
    val rangeBurn: String? = null,
    val image: ImageData? = null,
    val resource: String? = null
)

@Serializable
data class LevelTipData(
    val label: List<String>? = null,
    val effect: List<String>? = null
)

@Serializable
data class PassiveData(
    val name: String? = null,
    val description: String? = null,
    val image: ImageData? = null
)