package com.extra.opexplorer.data.model.SNK.Episodes

import java.io.Serializable

data class ResultEp(
    val characters: List<String>,
    val episode: String,
    val id: Int,
    val img: String,
    val name: String
): Serializable