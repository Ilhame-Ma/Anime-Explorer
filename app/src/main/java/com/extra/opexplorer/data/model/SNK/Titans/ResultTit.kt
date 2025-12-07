package com.extra.opexplorer.data.model.SNK.Titans

import java.io.Serializable

data class ResultTit(
    val abilities: List<String>,
    val allegiance: String,
    val current_inheritor: String,
    val former_inheritors: List<String>,
    val height: String,
    val id: Int,
    val img: String,
    val name: String
): Serializable