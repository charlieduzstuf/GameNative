<<<<<<<< HEAD:app/src/main/java/app/gamenative/ui/data/ChatState.kt
package app.gamenative.ui.data

import app.gamenative.data.Emoticon
import app.gamenative.data.FriendMessage
import app.gamenative.data.SteamFriend

data class ChatState(
    val friend: SteamFriend = SteamFriend(0),
    val messages: List<FriendMessage> = listOf(),
    val emoticons: List<Emoticon> = listOf(),
    val isLoading: Boolean = true,
)
========
package com.OxGames.Pluvia.ui.screen.chat

import com.OxGames.Pluvia.data.Emoticon
import com.OxGames.Pluvia.data.FriendMessage
import com.OxGames.Pluvia.data.SteamFriend

data class ChatState(
    val friend: SteamFriend = SteamFriend(0),
    val messages: List<FriendMessage> = listOf(),
    val emoticons: List<Emoticon> = listOf(),
    val isLoading: Boolean = true,
)
>>>>>>>> pluvia/master:app/src/main/java/app/gamenative/ui/screen/chat/ChatState.kt
