package com.extra.opexplorer.viewmodel.SNK

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.data.repository.SnkRepository
import kotlinx.coroutines.launch

class SnkCharactersViewModel(
    private val repository: SnkRepository = SnkRepository()
) : ViewModel() {

    val characters = MutableLiveData<List<Result>>()

    fun loadCharacters() {
        viewModelScope.launch {
            characters.value = repository.getCharacters()
        }
    }
}
