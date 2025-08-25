package com.dam.p3_alten_felixcorraltejero.data.usecase

import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class GetAllNewsUseCaseImpl(
    private val repository: NewsRepository
) : GetAllNewsUseCase {
    override suspend fun invoke(): Flow<List<NewsBo>> = repository.getNews()
}