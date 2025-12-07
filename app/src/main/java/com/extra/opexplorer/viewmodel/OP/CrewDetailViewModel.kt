package com.extra.opexplorer.viewmodel.OP

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.OP.CrewItem
import com.extra.opexplorer.data.repository.OnePieceRepository
import kotlinx.coroutines.launch

class CrewDetailViewModel(
    private val repository: OnePieceRepository = OnePieceRepository()
) : ViewModel() {

    val crew = MutableLiveData<CrewItem>()
    val loading = MutableLiveData<Boolean>()

    fun loadCrew(id: Int) {
        loading.value = true
        viewModelScope.launch {
            try {
                val result = repository.getCrewDetail(id)
                crew.value = result
            } finally {
                loading.value = false
            }
        }
    }

}
