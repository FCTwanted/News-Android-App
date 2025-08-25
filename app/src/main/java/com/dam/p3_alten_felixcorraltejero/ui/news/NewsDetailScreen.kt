package com.dam.p3_alten_felixcorraltejero.ui.news

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dam.p3_alten_felixcorraltejero.R
import com.dam.p3_alten_felixcorraltejero.data.model.AuthorBo
import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl
import com.dam.p3_alten_felixcorraltejero.ui.components.InterestChip

@Composable
fun NewsDetailScreen(
    newsId: String?,
    onBackClick: () -> Unit,
    viewModel: NewsDetailViewModel
) {
    val newsDetail by viewModel.newsDetail.collectAsState()

    LaunchedEffect(newsId) {
        if (newsId != null) viewModel.loadNewsDetail(newsId)
    }

    Scaffold { innerPadding ->
        newsDetail?.let { news ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                Image(
                    painter = painterResource(
                        id = NewsRepositoryImpl.getNewsImageResource(news.imageUrl)
                    ),
                    contentDescription = stringResource(R.string.news_detail__image_desc),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = news.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = news.description,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    AuthorInfo(author = news.author, readTime = news.readTime)
                    Text(
                        text = news.content,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
                    )
                    InterestsSection(interests = news.interests)
                }
            }
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}
@Composable
fun AuthorInfo(author: AuthorBo, readTime: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(MaterialTheme.shapes.medium),
            contentAlignment = Alignment.Center
        ) {
            if (author.profileImage.isNotBlank()) {
                Image(
                    painter = painterResource(
                        id = NewsRepositoryImpl.getNewsImageResource(author.profileImage)
                    ),
                    contentDescription = stringResource(R.string.news_detail__author_img),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    painter = painterResource(R.drawable.img__author_1),
                    contentDescription = stringResource(R.string.news_detail__author_img),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = author.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = readTime,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
@Composable
fun InterestsSection(interests: List<InterestBo>) {
    Column {
        Text(
            text = stringResource(R.string.news_detail__interests_related),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(interests) { interest ->
                InterestChip(interest = interest)
            }
        }
    }
}