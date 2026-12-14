<<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/data/UserLoginState.kt
package app.gamenative.ui.data
========
package com.OxGames.Pluvia.ui.screen.login
>>>>>>>> pluvia/master:app/src/main/java/app/gamenative/ui/screen/login/LoginState.kt

import app.gamenative.enums.LoginResult
import app.gamenative.enums.LoginScreen

data class LoginState(
    val username: String = "",
    val password: String = "",
    val rememberSession: Boolean = false,
    val twoFactorCode: String = "",

    val isSteamConnected: Boolean = false,
    val isLoggingIn: Boolean = false,

    val loginResult: LoginResult = LoginResult.Failed,
    val loginScreen: LoginScreen = LoginScreen.CREDENTIAL,

    val previousCodeIncorrect: Boolean = false,

    val email: String? = null,

    val qrCode: String? = null,
    val isQrFailed: Boolean = false,
    val lastTwoFactorMethod: String? = null,
) {
    override fun toString(): String {
        return "UserLoginState(" +
            "username='$username', " +
            "password='$password', " +
            "rememberSession=$rememberSession, " +
            "twoFactorCode='$twoFactorCode', " +
            "isSteamConnected=$isSteamConnected, " +
            "isLoggingIn=$isLoggingIn, " +
            "loginResult=$loginResult, " +
            "loginScreen=$loginScreen, " +
            "previousCodeIncorrect=$previousCodeIncorrect, " +
            "email=$email, " +
            "qrCode=$qrCode, " +
            "isQrFailed=$isQrFailed, " +
            "lastTwoFactorMethod=$lastTwoFactorMethod" +
            ")"
    }
}
