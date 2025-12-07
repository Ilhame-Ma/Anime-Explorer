package com.extra.opexplorer.viewmodel.SNK

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.SNK.Titans.ResultTit
import com.extra.opexplorer.data.repository.SnkRepository
import com.extra.opexplorer.data.model.SNK.Char.Result
import kotlinx.coroutines.launch

class SnkTitansViewModel(
    private val repository: SnkRepository = SnkRepository()
) : ViewModel() {

    val tit = MutableLiveData<List<ResultTit>>()
    val currentInheritor = MutableLiveData<Result?>()
    val formerInheritors = MutableLiveData<List<Result>>()

    fun loadTitans() {
        viewModelScope.launch {
            tit.value = repository.getTitans()
        }
    }

    fun loadInheritors(titan: ResultTit) {
        viewModelScope.launch {

            currentInheritor.value = try {
                repository.getCharacterByUrl(titan.current_inheritor)
            } catch (e: Exception) {
                null
            }

            val list = titan.former_inheritors.mapNotNull { url ->
                try {
                    repository.getCharacterByUrl(url)
                } catch (e: Exception) {
                    null
                }
            }

            formerInheritors.value = list
        }
    }
}

