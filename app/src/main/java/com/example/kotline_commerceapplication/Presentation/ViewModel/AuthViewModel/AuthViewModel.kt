package com.example.kotline_commerceapplication.Presentation.ViewModel.AuthViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotline_commerceapplication.Core.Inputs.LoginInput
import com.example.kotline_commerceapplication.Core.Inputs.RegisterInput
import com.example.kotline_commerceapplication.Core.LocalStorage.LocalStorage
import com.example.kotline_commerceapplication.Data.DataSource.AuthApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class AuthViewModel @Inject constructor(
    private val localStorage: LocalStorage,
    private val authApiService: AuthApiService

) : ViewModel(
) {
    private val _loginState = MutableStateFlow<AuthState>(AuthState.AuthInitState)
    private val _registerState = MutableStateFlow<AuthState>(AuthState.AuthInitState)
    var loginState = _loginState.asStateFlow()
    var registerState = _registerState.asStateFlow()
    fun register(registerInput: RegisterInput) {

        viewModelScope.launch {

            if (
                registerInput.email.isBlank() ||
                registerInput.password.isBlank()
            ) {
                _registerState.value =
                    AuthState.AuthFailureState
                return@launch
            }

            _registerState.value =
                AuthState.AuthLoadingState

            try {

                authApiService.register(registerInput)

                _registerState.value =
                    AuthState.AuthSuccessState

            } catch (e: Exception) {

                e.printStackTrace()

                _registerState.value =
                    AuthState.AuthFailureState
            }
        }
    }


    fun login(email: String, password: String) {

        viewModelScope.launch {

            _loginState.value = AuthState.AuthLoadingState

            try {

                val response = authApiService.login(
                    LoginInput(email, password)
                )

                localStorage.saveToken(
                    response.accessToken ?: ""
                )

                _loginState.value =
                    AuthState.AuthSuccessState

            } catch (e: Exception) {

                e.printStackTrace()

                _loginState.value =
                    AuthState.AuthFailureState
            }
        }
    }
}

