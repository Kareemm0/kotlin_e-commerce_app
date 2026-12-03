package com.example.kotline_commerceapplication.App

sealed class Routes(val route: String) {
    object Splash : Routes("splash_screen")
    object Login : Routes("login_screen")
    object SignUp : Routes("SignUp_screen")
    object ForgetPassword : Routes("forgetPassword_screen")
    object ResetPassword : Routes("resetPassword_screen")
    object Onboarding : Routes("Onboarding_screen")
    object Main : Routes("MainScreen")
    object Home : Routes("HomeScreen")
    object Favorite : Routes("FavoriteScreen")
    object Settings : Routes("SettingsScreen")
    object Cart : Routes("CartScreen")
    object Verification : Routes("VerificationScreen/{email}") {
        fun onVerificationRoute(email: String): String {
            return "VerificationScreen/${android.net.Uri.encode(email)}"
        }
    }

    object ProductDetails : Routes("ProductDetails/{id}") {
        fun onProductDetailsRoute(id: String): String {
            return "ProductDetails/$id"
        }
    }

}