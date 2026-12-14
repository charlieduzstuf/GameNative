<<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/model/HomeViewModel.kt
package app.gamenative.ui.model

import androidx.lifecycle.ViewModel
import app.gamenative.ui.data.HomeState
import app.gamenative.ui.enums.HomeDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {
    private val _homeState = MutableStateFlow(HomeState())
    val homeState: StateFlow<HomeState> = _homeState.asStateFlow()

    fun onDestination(destination: HomeDestination) {
        _homeState.update { currentState ->
            currentState.copy(currentDestination = destination)
        }
    }

    fun onConfirmExit(value: Boolean) {
        _homeState.update { currentState ->
            currentState.copy(confirmExit = value)
        }
    }
}
========
package com.OxGames.Pluvia.ui.screen

import androidx.lifecycle.ViewModel
import com.OxGames.Pluvia.enums.HomeDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import timber.log.Timber

class HomeViewModel : ViewModel() {
    private val _homeState = MutableStateFlow(HomeState())
    val homeState: StateFlow<HomeState> = _homeState.asStateFlow()

    init {
        Timber.d("Initializing")
    }

    override fun onCleared() {
        super.onCleared()
        Timber.d("onCleared")
    }

    fun onDestination(destination: HomeDestination) {
        _homeState.update { currentState ->
            currentState.copy(currentDestination = destination)
        }
    }

    fun onConfirmExit(value: Boolean) {
        _homeState.update { currentState ->
            currentState.copy(confirmExit = value)
        }
    }
}
>>>>>>>> pluvia/master:app/src/main/java/app/gamenative/ui/screen/HomeViewModel.kt
