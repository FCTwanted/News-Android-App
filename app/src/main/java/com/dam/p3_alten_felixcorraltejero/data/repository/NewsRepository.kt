package com.dam.p3_alten_felixcorraltejero.data.repository

import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo
import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getNews(): Flow<List<NewsBo>>
    suspend fun getNewsById(id: String): NewsBo?
    suspend fun getInterests(): Flow<List<InterestBo>>
}