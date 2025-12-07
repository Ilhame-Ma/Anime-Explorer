package com.extra.opexplorer.viewmodel.Auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.repository.AuthRepository
import com.extra.opexplorer.data.repository.LoginRepository
import kotlinx.coroutines.launch

class LoginViewModel (
    private val authRepository: AuthRepository = AuthRepository()
): ViewModel() {

    private val loginRepository = LoginRepository()

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _loginResult = MutableLiveData<Boolean>()
    val loginResult: LiveData<Boolean> get() = _loginResult

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    fun login(email: String, password: String) {
        _isLoading.value = true
        loginRepository.loginWithEmail(email, password) { success, error ->
            _isLoading.value = false
            if (success) {
                _loginResult.value = true
            } else {
                _errorMessage.value = error
                _loginResult.value = false
            }
        }
    }

    fun loginrWithGoogle(idToken: String) {
        _isLoading.value = true

        viewModelScope.launch {
            authRepository.signInWithGoogleCredential(
                idToken = idToken,
                onSuccess = {
                    _isLoading.postValue(false)
                    _loginResult.postValue(true)
                },
                onFailure = { msg ->
                    _isLoading.postValue(false)
                    _errorMessage.postValue(msg)
                }
            )
        }
    }
}



