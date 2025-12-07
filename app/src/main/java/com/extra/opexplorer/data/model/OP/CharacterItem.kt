package com.extra.opexplorer.data.model.OP

data class CharacterItem(
    val age: String,
    val bounty: String,
    val crew: CrewItem,
    val fruit: Fruit?,
    val id: Int,
    val job: String,
    val name: String,
    val size: String,
    val status: String
)