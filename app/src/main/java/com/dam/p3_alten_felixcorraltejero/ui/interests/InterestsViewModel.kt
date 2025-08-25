package com.dam.p3_alten_felixcorraltejero.ui.interests

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepository
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InterestsViewModel(
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _interests = MutableStateFlow<List<InterestBo>>(emptyList())
    val interests: StateFlow<List<InterestBo>> = _interests

    init {
        loadInterests()
    }

    private fun loadInterests() {
        viewModelScope.launch {
            newsRepository.getInterests().collect { interestsList ->
                _interests.value = interestsList
            }
        }
    }

    fun toggleInterestSelection(interestId: String) {
        _interests.value = _interests.value.map { interest ->
            if (interest.id == interestId) {
                interest.copy(isSelected = !interest.isSelected)
            } else {
                interest
            }
        }
    }

    fun getSelectedInterests(): List<String> {
        return _interests.value
            .filter { it.isSelected }
            .map { it.id }
    }

    override fun onCleared() {
        val selected = getSelectedInterests()
        if (newsRepository is NewsRepositoryImpl) {
            newsRepository.setSelectedInterests(selected)
        }
        super.onCleared()
    }
}