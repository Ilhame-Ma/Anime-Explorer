package com.extra.opexplorer.viewmodel.OP

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.model.OP.CharacterItem
import com.extra.opexplorer.data.repository.OnePieceRepository
import kotlinx.coroutines.launch

class CharactersViewModel (
    private val repository: OnePieceRepository = OnePieceRepository()
    ) : ViewModel() {

        val characters = MutableLiveData<List<CharacterItem>>()
        val loading = MutableLiveData<Boolean>()

        fun loadCharacters() {
            loading.value = true
            viewModelScope.launch {
                try {
                    characters.value = repository.getCharacters()
                } finally {
                    loading.value = false
                }
            }
        }
}