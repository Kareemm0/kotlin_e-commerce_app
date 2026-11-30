package com.example.kotline_commerceapplication.Presentation.Screens

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kotline_commerceapplication.App.Routes
import com.example.kotline_commerceapplication.Core.Component.CustomAppButton
import com.example.kotline_commerceapplication.Core.Component.CustomAppImage
import com.example.kotline_commerceapplication.Core.Extensions.H
import com.example.kotline_commerceapplication.Core.Utils.AppColors
import com.example.kotline_commerceapplication.Presentation.ViewModel.AuthViewModel.AuthState
import com.example.kotline_commerceapplication.Presentation.ViewModel.AuthViewModel.AuthViewModel
import com.example.kotline_commerceapplication.Presentation.component.AuthHeaderText
import com.example.kotline_commerceapplication.Presentation.component.CustomAuthText
import com.example.kotline_commerceapplication.Presentation.component.CustomTextFormFiled
import com.example.kotline_commerceapplication.R

@Composable
fun LoginScreen(
    controller: NavController
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isEmailError by remember { mutableStateOf("") }
    var isPasswordError by remember { mutableStateOf("") }
    val scroll = rememberScrollState()
    val viewModel: AuthViewModel = hiltViewModel()
    var loginState = viewModel.loginState
    val loginStateValue by loginState.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(loginStateValue) {

        if (loginStateValue is AuthState.AuthSuccessState) {
            println("  =========== Login Function is Work Well and Run ========")
            Toast.makeText(context, "Login Successfully", Toast.LENGTH_SHORT).show()
            controller.navigate(Routes.Main.route)
        }
    }
    Column(
        verticalArrangement = Arrangement.Center,

        modifier = Modifier
            .verticalScroll(scroll)
            .fillMaxSize()
            .fillMaxWidth()
            .padding(
                vertical = 40.dp, horizontal = 16.dp
            )
    ) {
        AuthHeaderText(
            "Welcome Back , Sign In "
        )
        24.H
        CustomAppImage(
            R.drawable.login, "", Modifier
                .fillMaxWidth()
                .height(250.dp)
        )
        16.H
        /// Email Filed
        CustomTextFormFiled(
            email,
            onValueChange = { email = it },
            placeholder = {
                Text("Enter Your Email Address")
            },
            isError = isEmailError.isNotEmpty(),
            supportingText = {
                if (isEmailError.isNotEmpty()) {
                    Text(
                        text = isEmailError,
                        color = AppColors.red
                    )
                }
            }
        )
        16.H
        /// Password Felid
        CustomTextFormFiled(
            password,
            onValueChange = {
                password = it
                println("Password length: ${it.length}")
            },
            placeholder = {
                Text("Enter Your Password")
            },
            isError = isPasswordError.isNotEmpty(),
            supportingText = {
                if (isPasswordError.isNotEmpty()) {
                    Text(
                        text = isPasswordError,
                        color = AppColors.red
                    )
                }
            },
            isPassword = true,
        )
        8.H
        Text(
            "Forget Password ? ", textAlign = TextAlign.Right,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = {
                    controller.navigate(Routes.ForgetPassword.route)
                }),
            color = AppColors.primaryColor,
            fontWeight = FontWeight.W700
        )
        30.H
        CustomAppButton(
            isLoading = loginStateValue !is AuthState.AuthLoadingState,
            enable = loginStateValue !is AuthState.AuthLoadingState,
            onClick = {
                isEmailError = if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    "Email is required"
                } else {
                    ""
                }
                isPasswordError = if (password.length < 8) {
                    "Password must be at least 8 characters"
                } else {
                    ""
                }

                if (isEmailError.isEmpty() && isPasswordError.isEmpty()) {
                    println(" =================== Login Press On Button")
                    viewModel.login(
                        email, password
                    )
                }

                //

            }, text = "Login", modifier = Modifier.fillMaxWidth()
        )
        16.H
        CustomAuthText(navigatorController = controller)


    }
}
