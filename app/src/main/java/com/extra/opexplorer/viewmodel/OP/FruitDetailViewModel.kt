package com.extra.opexplorer.viewmodel.OP

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.data.repository.OnePieceRepository
import kotlinx.coroutines.launch

class FruitDetailViewModel(
    private val repository: OnePieceRepository = OnePieceRepository()
) : ViewModel() {

    val fruit = MutableLiveData<Fruit>()

    fun loadFruit(id: Int) {
        viewModelScope.launch {
            val list = repository.getFruits()
            fruit.value = list.find { it.id == id }
        }
    }
}
