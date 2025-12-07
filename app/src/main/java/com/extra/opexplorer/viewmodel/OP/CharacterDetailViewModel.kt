package com.extra.opexplorer.viewmodel.OP

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.OP.CharacterItem
import com.extra.opexplorer.data.repository.OnePieceRepository
import kotlinx.coroutines.launch

class CharacterDetailViewModel(
    private val repository: OnePieceRepository = OnePieceRepository()
) : ViewModel() {

    val character = MutableLiveData<CharacterItem>()
    val loading = MutableLiveData<Boolean>()

    fun loadCharacter(id: Int) {
        loading.value = true
        viewModelScope.launch {
            try {
                val result = repository.getCharacterDetail(id)
                character.value = result
            } finally {
                loading.value = false
            }
        }
    }
}