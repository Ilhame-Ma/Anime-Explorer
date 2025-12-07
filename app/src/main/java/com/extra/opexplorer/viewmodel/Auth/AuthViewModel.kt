package com.extra.opexplorer.viewmodel.Auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.extra.opexplorer.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    fun signInWithGoogle(idToken: String) {
        _authState.value = AuthState.Loading

        viewModelScope.launch {
            authRepository.signInWithGoogleCredential(
                idToken = idToken,
                onSuccess = { _authState.value = AuthState.Success },
                onFailure = { msg -> _authState.value = AuthState.Error(msg) }
            )
        }
    }

    fun isLoggedIn(): Boolean = authRepository.isLoggedIn()
    fun signOut() = authRepository.signOut()
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}
