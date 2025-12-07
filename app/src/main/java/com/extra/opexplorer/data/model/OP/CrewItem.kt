package com.extra.opexplorer.data.model.OP

data class CrewItem(
    val description: Any,
    val id: Int,
    val is_yonko: Boolean,
    val name: String,
    val number: String,
    val roman_name: String,
    val status: String,
    val total_prime: String
)