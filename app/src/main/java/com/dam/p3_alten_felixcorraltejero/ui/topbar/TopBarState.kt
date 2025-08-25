package com.dam.p3_alten_felixcorraltejero.ui.topbar

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

class TopAppBarState(
    var query: MutableState<String> = mutableStateOf(""),
    val onQueryChange: (String) -> Unit = {}
)