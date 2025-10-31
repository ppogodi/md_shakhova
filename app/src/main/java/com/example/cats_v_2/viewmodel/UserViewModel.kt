package com.example.cats_v_2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cats_v_2.auth.AuthService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(private val authService: AuthService = AuthService()) : ViewModel() {

    private val _isLoggedIn = MutableStateFlow(authService.isUserLoggedIn())
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _authError = MutableStateFlow<String?>(null)
    val authError: StateFlow<String?> = _authError.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun signUp(email: String, password: String, name: String) {
        _isLoading.value = true
        _authError.value = null

        viewModelScope.launch {
            val success = authService.signUpWithEmail(email, password, name)
            if (success) {
                _isLoggedIn.value = true
            } else {
                _authError.value = "Ошибка регистрации. Проверьте данные."
            }
            _isLoading.value = false
        }
    }

    fun signIn(email: String, password: String) {
        _isLoading.value = true
        _authError.value = null

        viewModelScope.launch {
            val success = authService.signInWithEmail(email, password)
            if (success) {
                _isLoggedIn.value = true
            } else {
                _authError.value = "Ошибка входа. Проверьте email и пароль."
            }
            _isLoading.value = false
        }
    }

    fun signOut() {
        authService.signOut()
        _isLoggedIn.value = false
    }

    fun clearError() {
        _authError.value = null
    }
}