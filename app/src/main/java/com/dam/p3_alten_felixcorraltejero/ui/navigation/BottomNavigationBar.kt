package com.dam.p3_alten_felixcorraltejero.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.dam.p3_alten_felixcorraltejero.R

@Composable
fun BottomNavigationBar(
    onNewsSelected: () -> Unit,
    onInterestsSelected: () -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = onNewsSelected,
            icon = { Icon(Icons.Filled.Home,
                stringResource(R.string.bottom_bar__icon_news_description)
            ) }
        )
        NavigationBarItem(
            selected = false,
            onClick = onInterestsSelected,
            icon = { Icon(Icons.Filled.List,
                stringResource(R.string.bottom_bar__icon_interests_description)
            ) }
        )
    }
}