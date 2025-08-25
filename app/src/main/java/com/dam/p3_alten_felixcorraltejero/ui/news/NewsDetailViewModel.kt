package com.dam.p3_alten_felixcorraltejero.ui.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepository
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NewsDetailViewModel(
    private val newsRepository: NewsRepository
) : ViewModel() {
    private val _newsDetail = MutableStateFlow<NewsBo?>(null)
    val newsDetail: StateFlow<NewsBo?> = _newsDetail

    fun loadNewsDetail(newsId: String) {
        viewModelScope.launch {
            _newsDetail.value = newsRepository.getNewsById(newsId)
        }
    }
}