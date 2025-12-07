package com.extra.opexplorer.data.repository

import com.extra.opexplorer.data.net.ApiClient
import com.extra.opexplorer.data.net.SnkApi
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.data.model.SNK.Episodes.Episode
import com.extra.opexplorer.data.model.SNK.Episodes.ResultEp
import com.extra.opexplorer.data.model.SNK.Loc.ResultLoc
import com.extra.opexplorer.data.model.SNK.Titans.ResultTit

class SnkRepository {

    private val apiSNK: SnkApi =
        ApiClient.getRetrofit("https://api.attackontitanapi.com/")
            .create(SnkApi::class.java)


    suspend fun getCharacters(): List<Result> {
        val response = apiSNK.getCharacters()
        return response.results
    }

    suspend fun getCharacterDetail(id: Int): Result {
        return apiSNK.getCharacterDetail(id)
    }

    suspend fun getLocations(): List<ResultLoc> {
        val response = apiSNK.getLocations()
        return response.results
    }

    suspend fun getLocationDetail(id: Int): ResultLoc {
        return apiSNK.getLocationDetail(id)
    }

    suspend fun getTitans(): List<ResultTit> {
        val response = apiSNK.getTitans()
        return response.results
    }

    suspend fun getTitanDetail(id: Int): ResultTit {
        return apiSNK.getTitanDetail(id)
    }

    suspend fun getEpisode(debutUrl: String): ResultEp {
        return apiSNK.getEpisodeByUrl(debutUrl)
    }

    suspend fun getCharacterByUrl(url: String): Result {
        return apiSNK.getCharacterByUrl(url)
    }

}
