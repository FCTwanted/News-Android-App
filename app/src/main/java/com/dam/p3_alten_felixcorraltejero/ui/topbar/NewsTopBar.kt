package com.dam.p3_alten_felixcorraltejero.ui.topbar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import com.dam.p3_alten_felixcorraltejero.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsTopBar(
    state: TopAppBarState,
    isSearching: Boolean,
    onSearchToggle: (Boolean) -> Unit,
    isDetailScreen: Boolean = false,
    isInterestsScreen: Boolean = false,
    onBackClick: (() -> Unit)? = null,
    onApplyClick: (() -> Unit)? = null,
    newsDetail: NewsBo? = null
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(isSearching) {
        if (isSearching) {
            focusRequester.requestFocus()
            keyboardController?.show()
        } else {
            focusManager.clearFocus()
            keyboardController?.hide()
        }
    }
    CenterAlignedTopAppBar(
        title = {
            when {
                isDetailScreen -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        newsDetail?.let {
                            Image(
                                painter = painterResource(
                                    id = NewsRepositoryImpl.getNewsImageResource(it.imageUrl)
                                ),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        Text(
                            text = stringResource(R.string.news_list__detail_header),
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
                isInterestsScreen -> {
                    Text(stringResource(R.string.interests__title))
                }
                isSearching -> {
                    SearchTextField(state, focusRequester)
                }
                else -> {
                    Text(stringResource(R.string.top_bar__header_text))
                }
            }
        },
        navigationIcon = {
            if ((isDetailScreen || isInterestsScreen) && onBackClick != null) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }
            }
        },
        actions = {
            when {
                isInterestsScreen -> {
                    TextButton(onClick = { onApplyClick?.invoke() }) {
                        Text(stringResource(R.string.apply))
                    }
                }
                !isDetailScreen && !isInterestsScreen -> {
                    IconButton(onClick = {
                        onSearchToggle(!isSearching)
                        if (!isSearching) state.onQueryChange("")
                    }) {
                        Icon(
                            imageVector = if (isSearching) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = stringResource(R.string.top_bar__search_icon_description)
                        )
                    }
                }
            }
        }
    )
}
@Composable
private fun SearchTextField(state: TopAppBarState, focusRequester: FocusRequester) {
    TextField(
        value = state.query.value,
        onValueChange = state.onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .focusRequester(focusRequester),
        placeholder = { Text(stringResource(R.string.top_bar__search_news_placeholder)) },
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}