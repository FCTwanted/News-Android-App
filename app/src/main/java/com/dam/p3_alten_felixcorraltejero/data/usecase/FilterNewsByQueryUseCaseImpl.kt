package com.dam.p3_alten_felixcorraltejero.data.usecase

import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo

class FilterNewsByQueryUseCaseImpl : FilterNewsByQueryUseCase {
    override fun invoke(
        query: String,
        news: List<NewsBo>,
        selectedInterests: List<String>
    ): List<NewsBo> {
        val filteredByQuery = if (query.isNotBlank()) {
            news.filter { newsItem ->
                newsItem.title.contains(query, ignoreCase = true) ||
                newsItem.description.contains(query, ignoreCase = true) ||
                newsItem.author.name.contains(query, ignoreCase = true)
            }
        } else {
            news
        }

        return if (selectedInterests.isNotEmpty()) {
            filteredByQuery.filter { newsItem ->
                newsItem.interests.any { interest ->
                    selectedInterests.contains(interest.id)
                }
            }
        } else {
            filteredByQuery
        }
    }
}