package com.dam.p3_alten_felixcorraltejero.ui.news

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dam.p3_alten_felixcorraltejero.data.model.NewsBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepository
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl
import com.dam.p3_alten_felixcorraltejero.data.usecase.FilterNewsByQueryUseCase
import com.dam.p3_alten_felixcorraltejero.data.usecase.GetAllNewsUseCase
import com.dam.p3_alten_felixcorraltejero.ui.topbar.TopAppBarState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    getAllNewsUseCase: GetAllNewsUseCase,
    private val filterNewsUseCase: FilterNewsByQueryUseCase,
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _queryString = mutableStateOf("")
    val queryString: MutableState<String> = _queryString
    val topAppBarState = TopAppBarState(
        query = _queryString,
        onQueryChange = { newQuery ->
            queryString.value = newQuery
            applyFilters()
        }
    )
    var isSearching by mutableStateOf(false)
    private val allNews = MutableStateFlow<List<NewsBo>>(emptyList())
    internal val filteredNews = MutableStateFlow<List<NewsBo>>(emptyList())
    private val _selectedInterests = MutableStateFlow<List<String>>(emptyList())

    fun setSelectedInterests(interestIds: List<String>) {
        viewModelScope.launch {
            _selectedInterests.value = interestIds
            if (newsRepository is NewsRepositoryImpl) {
                newsRepository.setSelectedInterests(interestIds)
            }
            applyFilters()
        }
    }

    private fun applyFilters() {
        val filtered = filterNewsUseCase(
            queryString.value,
            allNews.value,
            selectedInterests = _selectedInterests.value
        )
        filteredNews.value = filtered.toList()
    }

    init {
        viewModelScope.launch {
            getAllNewsUseCase().collect { news ->
                allNews.value = news
                applyFilters()
            }
        }
        loadInterestsSelection()
    }

    private fun loadInterestsSelection() {
        viewModelScope.launch {
            if (newsRepository is NewsRepositoryImpl) {
                _selectedInterests.value = newsRepository.getSelectedInterests().toList()
            }
        }
    }
}