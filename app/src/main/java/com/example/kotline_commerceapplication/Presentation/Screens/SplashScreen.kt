package com.example.kotline_commerceapplication.Presentation.Screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kotline_commerceapplication.App.Routes
import com.example.kotline_commerceapplication.Core.Component.CustomAppImage
import com.example.kotline_commerceapplication.Core.LocalStorage.LocalStorage
import com.example.kotline_commerceapplication.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

@Composable
fun SplashScreen(
    navController: NavController,
    localStorage: LocalStorage
) {
    LaunchedEffect(Unit)
    {
        delay(2000)
        val token = localStorage.getToken.first()

        if (token.isNullOrBlank()) {
            navController.navigate(Routes.Login.route) {
                popUpTo(
                    route = Routes.Splash.route
                ) {
                    inclusive = true

                }
            }

        } else {
            navController.navigate(Routes.Home.route)
            {
                popUpTo(
                    route = Routes.Splash.route
                ) {
                    inclusive = true

                }
            }
        }

    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        CustomAppImage(
            R.drawable.app_logo, "", Modifier
                .padding(
                    horizontal = 16.dp
                )
                .fillMaxWidth()
                .fillMaxHeight()
        )
    }
}
