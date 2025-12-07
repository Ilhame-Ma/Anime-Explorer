package com.extra.opexplorer.data.model.OP

import java.io.Serializable

data class Fruit(
    val description: String,
    val filename: String,
    val id: Int,
    val name: String,
    val roman_name: String,
    val technicalFile: String,
    val type: String
): Serializable