package com.dam.p3_alten_felixcorraltejero.data.usecase

import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo

interface FilterNewsByQueryUseCase {
    operator fun invoke(query: String, news: List<NewsBo>, selectedInterests: List<String>): List<NewsBo>
}