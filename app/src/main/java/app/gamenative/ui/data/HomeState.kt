<<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/data/HomeState.kt
package app.gamenative.ui.data

import app.gamenative.PrefManager
import app.gamenative.ui.enums.HomeDestination

data class HomeState(
    val currentDestination: HomeDestination = PrefManager.startScreen,
    val confirmExit: Boolean = false,
)
========
package com.OxGames.Pluvia.ui.screen

import com.OxGames.Pluvia.PrefManager
import com.OxGames.Pluvia.enums.HomeDestination

data class HomeState(
    val currentDestination: HomeDestination = PrefManager.startScreen,
    val confirmExit: Boolean = false,
)
>>>>>>>> pluvia/master:app/src/main/java/app/gamenative/ui/screen/HomeState.kt
