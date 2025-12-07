package com.extra.opexplorer.data.net

import com.extra.opexplorer.data.model.OP.CharacterItem
import com.extra.opexplorer.data.model.OP.CrewItem
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.data.model.SNK.Char.Character
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.data.model.SNK.Episodes.Episode
import com.extra.opexplorer.data.model.SNK.Episodes.ResultEp
import com.extra.opexplorer.data.model.SNK.Loc.Location
import com.extra.opexplorer.data.model.SNK.Loc.ResultLoc
import com.extra.opexplorer.data.model.SNK.Titans.ResultTit
import com.extra.opexplorer.data.model.SNK.Titans.Titan
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

interface OnePieceApi {

    @GET("characters/en")
    suspend fun getCharacters(): List<CharacterItem>

    @GET("characters/en/{id}")
    suspend fun getCharacterDetail(@Path("id") id: Int): CharacterItem

    @GET("crews/en")
    suspend fun getCrews(): List<CrewItem>

    @GET("crews/en/{id}")
    suspend fun getCrewDetail(@Path("id") id: Int): CrewItem

    @GET("fruits/en")
    suspend fun getFruits(): List<Fruit>
}

interface SnkApi {

    @GET("characters")
    suspend fun getCharacters(): Character

    @GET("characters/{id}")
    suspend fun getCharacterDetail(@Path("id") id: Int): Result

    @GET("locations")
    suspend fun getLocations(): Location

    @GET("locations/{id}")
    suspend fun getLocationDetail(@Path("id") id: Int): ResultLoc

    @GET("titans")
    suspend fun getTitans(): Titan

    @GET("titans/{id}")
    suspend fun getTitanDetail(@Path("id") id: Int): ResultTit

    @GET
    suspend fun getEpisodeByUrl(@Url url: String): ResultEp

    @GET
    suspend fun getCharacterByUrl(@Url url: String): Result
}


