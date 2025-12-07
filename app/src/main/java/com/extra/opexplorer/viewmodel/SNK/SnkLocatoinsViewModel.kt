package com.extra.opexplorer.viewmodel.SNK

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.SNK.Episodes.Episode
import com.extra.opexplorer.data.model.SNK.Episodes.ResultEp
import com.extra.opexplorer.data.model.SNK.Loc.ResultLoc
import com.extra.opexplorer.data.repository.SnkRepository
import kotlinx.coroutines.launch

class SnkLocatoinsViewModel(
    private val repository: SnkRepository = SnkRepository()
) : ViewModel() {

    val loc = MutableLiveData<List<ResultLoc>>()

    fun loadLocations(){
        viewModelScope.launch {
            loc.value = repository.getLocations()
        }
    }

    val episode = MutableLiveData<ResultEp>()

    fun loadEpisode(url: String) {
        viewModelScope.launch {
            episode.value = repository.getEpisode(url)
        }
    }
}
