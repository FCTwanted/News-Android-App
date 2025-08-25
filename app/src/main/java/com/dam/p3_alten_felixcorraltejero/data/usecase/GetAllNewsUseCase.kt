package com.dam.p3_alten_felixcorraltejero.data.usecase

import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import kotlinx.coroutines.flow.Flow

interface GetAllNewsUseCase {
    suspend operator fun invoke(): Flow<List<NewsBo>>
}