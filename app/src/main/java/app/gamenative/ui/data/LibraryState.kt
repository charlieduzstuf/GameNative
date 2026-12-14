<<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/data/LibraryState.kt
package app.gamenative.ui.data

import app.gamenative.PrefManager
import app.gamenative.data.LibraryItem
import app.gamenative.ui.enums.AppFilter
import java.util.EnumSet

data class LibraryState(
    val appInfoSortType: EnumSet<AppFilter> = PrefManager.libraryFilter,
    val appInfoList: List<LibraryItem> = emptyList(),

    // Human readable, not 0-indexed
    val totalAppsInFilter: Int = 0,
    val currentPaginationPage: Int = 1,
    val lastPaginationPage: Int = 1,

    val modalBottomSheet: Boolean = false,

    val isSearching: Boolean = false,
    val searchQuery: String = "",
)
========
package com.OxGames.Pluvia.ui.screen.library

import com.OxGames.Pluvia.PrefManager
import com.OxGames.Pluvia.data.LibraryItem
import com.OxGames.Pluvia.enums.AppFilter
import java.util.EnumSet

data class LibraryState(
    val appInfoSortType: EnumSet<AppFilter> = PrefManager.libraryFilter,
    val appInfoList: List<LibraryItem> = emptyList(),
    val modalBottomSheet: Boolean = false,

    val isLoading: Boolean = false,
    val isSearching: Boolean = false,
    val searchQuery: String = "",
)
>>>>>>>> pluvia/master:app/src/main/java/app/gamenative/ui/screen/library/LibraryState.kt
