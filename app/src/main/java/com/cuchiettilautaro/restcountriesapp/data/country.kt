package com.cuchiettilautaro.restcountriesapp.data

data class Country(
    val name: Name,
    val capital: List<String>?,
    val region: String,
    val subregion: String?,
    val population: Long,
    val flags: Flags,
    val languages: Map<String, String>?,
    val currencies: Map<String, Currency>?,
    val maps: Maps
)

data class Name(
    val common: String,
    val official: String
)

data class Flags(
    val png: String
)

data class Currency(
    val name: String,
    val symbol: String
)

data class Maps(
    val googleMaps: String
)
