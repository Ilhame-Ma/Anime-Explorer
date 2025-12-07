package com.extra.opexplorer.viewmodel.OP

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.OP.CrewItem
import com.extra.opexplorer.data.repository.OnePieceRepository
import kotlinx.coroutines.launch

class CrewsViewModel(
    private val repository: OnePieceRepository = OnePieceRepository()
) : ViewModel() {

    val crews = MutableLiveData<List<CrewItem>>()
    val loading = MutableLiveData<Boolean>()

    fun loadCrews() {
        loading.value = true
        viewModelScope.launch {
            try {
                crews.value = repository.getCrews()
            } finally {
                loading.value = false
            }
        }
    }
}
