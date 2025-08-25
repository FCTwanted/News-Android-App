package com.dam.p3_alten_felixcorraltejero.ui.news

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.dam.p3_alten_felixcorraltejero.ui.components.NewsListItem
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dam.p3_alten_felixcorraltejero.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsListScreen(
    viewModel: NewsViewModel,
    onNewsClick: (String) -> Unit,
    onInterestsClick: () -> Unit
) {
    val news by viewModel.filteredNews.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) {
        if (news.isEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.news_list__no_coincidence_text),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp)
                        .wrapContentHeight()
                )
            }
        }
        else {
            itemsIndexed(news) { index, article ->
                NewsListItem(
                    news = article,
                    isFirstItem = index == 0,
                    onClick = { onNewsClick(article.id) }
                )

                if (index == 0) {
                    Divider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                } else {
                    Divider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}