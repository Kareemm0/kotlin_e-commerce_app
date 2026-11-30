package com.example.kotline_commerceapplication.Presentation.ViewModel.ForgetpasswordVeiwModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotline_commerceapplication.Core.Inputs.ResendOTPInput
import com.example.kotline_commerceapplication.Data.DataSource.ForgetPasswordDataSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForgetPasswordViewModel @Inject constructor(
    private val forgetPasswordApiService: ForgetPasswordDataSource
) : ViewModel() {

    private val _forgetPasswordState =
        MutableStateFlow<ForgetPasswordState>(
            ForgetPasswordState.ForgetPasswordInitState
        )

    val forgetPasswordState =
        _forgetPasswordState.asStateFlow()


    fun forgetPassword(email: String) {

        viewModelScope.launch {

            _forgetPasswordState.value =
                ForgetPasswordState.ForgetPasswordLoadingState

            try {

                val response = forgetPasswordApiService.forgetPassword(
                    body = ResendOTPInput(email)
                )

                _forgetPasswordState.value =
                    ForgetPasswordState.ForgetPasswordSuccessState(
                        response
                    )

            } catch (e: Exception) {

                e.printStackTrace()

                _forgetPasswordState.value =
                    ForgetPasswordState.ForgetPasswordFailureState
            }
        }
    }
}
