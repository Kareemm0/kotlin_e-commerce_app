package com.example.kotline_commerceapplication.Presentation.ViewModel.OTPViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotline_commerceapplication.Core.Inputs.ResendOTPInput
import com.example.kotline_commerceapplication.Core.Inputs.VerifyOTPInput
import com.example.kotline_commerceapplication.Data.DataSource.OTPApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OTPViewModel @Inject constructor(
    private val otpService: OTPApiService
) : ViewModel() {

    private val _resendOTPState =
        MutableStateFlow<OTPState>(OTPState.OTPInitState)

    val resendOTPState = _resendOTPState.asStateFlow()


    private val _verifyOTPState =
        MutableStateFlow<OTPState>(OTPState.OTPInitState)

    val verifyOTPState = _verifyOTPState.asStateFlow()


    private val _verifyEmailState =
        MutableStateFlow<OTPState>(OTPState.OTPInitState)

    val verifyEmailState = _verifyEmailState.asStateFlow()


    // Resend OTP
    fun resendOTP(email: String) {

        viewModelScope.launch {

            _resendOTPState.value =
                OTPState.ResendOTPLoadingState

            try {

                val response = otpService.resendOtp(
                    body = ResendOTPInput(email = email)
                )

                _resendOTPState.value =
                    OTPState.ResendOTPSuccessState(response)

            } catch (e: Exception) {

                e.printStackTrace()

                _resendOTPState.value =
                    OTPState.ResendOTPFailureState
            }
        }
    }


    // Verify OTP
    fun verifyOTP(body: VerifyOTPInput) {

        viewModelScope.launch {

            _verifyOTPState.value =
                OTPState.VerifyOTPLoadingState

            try {

                val response = otpService.verifyOTP(body)

                _verifyOTPState.value =
                    OTPState.VerifyOTPSuccessState(response)

            } catch (e: Exception) {

                e.printStackTrace()

                _verifyOTPState.value =
                    OTPState.VerifyOTPFailureState
            }
        }
    }


    // Verify Email
    fun verifyEmail(body: VerifyOTPInput) {

        viewModelScope.launch {

            _verifyEmailState.value =
                OTPState.VerifyEmailLoadingState

            try {

                otpService.verifyEmail(body)

                _verifyEmailState.value =
                    OTPState.VerifyEmailSuccessState

            } catch (e: Exception) {

                e.printStackTrace()

                _verifyEmailState.value =
                    OTPState.VerifyEmailFailureState
            }
        }
    }
}
