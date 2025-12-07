package com.extra.opexplorer.data.repository

import com.extra.opexplorer.data.model.OP.CharacterItem
import com.extra.opexplorer.data.model.OP.CrewItem
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.data.net.ApiClient
import com.extra.opexplorer.data.net.OnePieceApi

class OnePieceRepository {

    private val api: OnePieceApi =
        ApiClient.getRetrofit("https://api.api-onepiece.com/v2/")
            .create(OnePieceApi::class.java)

    suspend fun getCharacters(): List<CharacterItem> =
        api.getCharacters()

    suspend fun getCharacterDetail(id: Int) =
        api.getCharacterDetail(id)

    suspend fun getCrews(): List<CrewItem> =
        api.getCrews()

    suspend fun getCrewDetail(id: Int) =
        api.getCrewDetail(id)

    /*suspend fun getCrewDetail(id: Int): List<CrewItem> =
        api.getCrewDetail(id)*/

    suspend fun getFruits(): List<Fruit> =
        api.getFruits()
}