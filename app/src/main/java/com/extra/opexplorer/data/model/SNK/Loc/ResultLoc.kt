package com.extra.opexplorer.data.model.SNK.Loc

import java.io.Serializable

data class ResultLoc(
    val debut: String,
    val id: Int,
    val img: String,
    val name: String,
    val notable_former_inhabitants: List<Any>,
    val notable_inhabitants: List<String>,
    val region: String,
    val territory: String
): Serializable