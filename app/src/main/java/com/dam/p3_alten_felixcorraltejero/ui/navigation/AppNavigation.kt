package com.dam.p3_alten_felixcorraltejero.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.dam.p3_alten_felixcorraltejero.data.repository.NewsRepositoryImpl
import com.dam.p3_alten_felixcorraltejero.data.usecase.FilterNewsByQueryUseCaseImpl
import com.dam.p3_alten_felixcorraltejero.data.usecase.GetAllNewsUseCaseImpl
import com.dam.p3_alten_felixcorraltejero.ui.interests.InterestScreen
import com.dam.p3_alten_felixcorraltejero.ui.interests.InterestsViewModel
import com.dam.p3_alten_felixcorraltejero.ui.news.NewsDetailScreen
import com.dam.p3_alten_felixcorraltejero.ui.news.NewsDetailViewModel
import com.dam.p3_alten_felixcorraltejero.ui.news.NewsListScreen
import com.dam.p3_alten_felixcorraltejero.ui.news.NewsViewModel
import com.dam.p3_alten_felixcorraltejero.ui.topbar.NewsTopBar

object NavigationRoutes {
    const val NEWS_LIST = "news_list"
    const val INTERESTS = "interests"
    const val NEWS_DETAIL = "news_detail"
    const val NEWS_ID_PARAM = "newsId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: NavigationRoutes.NEWS_LIST

    val newsRepository = NewsRepositoryImpl
    val getAllNewsUseCase = GetAllNewsUseCaseImpl(newsRepository)
    val filterNewsUseCase = FilterNewsByQueryUseCaseImpl()

    val newsViewModel: NewsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return NewsViewModel(
                    getAllNewsUseCase = getAllNewsUseCase,
                    filterNewsUseCase = filterNewsUseCase,
                    newsRepository = newsRepository
                ) as T
            }
        }
    )

    val interestsViewModel: InterestsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return InterestsViewModel(
                    newsRepository = newsRepository
                ) as T
            }
        }
    )

    fun applyFiltersAndNavigateBack() {
        newsViewModel.setSelectedInterests(interestsViewModel.getSelectedInterests())
        navController.popBackStack()
    }

    Scaffold(
        topBar = {
            NewsTopBar(
                state = newsViewModel.topAppBarState,
                isSearching = newsViewModel.isSearching,
                onSearchToggle = { newsViewModel.isSearching = it },
                isDetailScreen = currentRoute.startsWith(NavigationRoutes.NEWS_DETAIL),
                isInterestsScreen = currentRoute == NavigationRoutes.INTERESTS,
                onBackClick = { navController.popBackStack() },
                onApplyClick = { applyFiltersAndNavigateBack() }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                onNewsSelected = { navController.navigate(NavigationRoutes.NEWS_LIST) },
                onInterestsSelected = { navController.navigate(NavigationRoutes.INTERESTS) }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavigationRoutes.NEWS_LIST,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(NavigationRoutes.NEWS_LIST) {
                NewsListScreen(
                    viewModel = newsViewModel,
                    onNewsClick = { newsId ->
                        navController.navigate(NavigationRoutes.NEWS_DETAIL+"/$newsId")
                    },
                    onInterestsClick = {
                        navController.navigate(NavigationRoutes.INTERESTS)
                    }
                )
            }
            composable(NavigationRoutes.INTERESTS) {
                InterestScreen(
                    onBackClick = { navController.popBackStack() },
                    onApplyFilters = { selectedInterests ->
                        newsViewModel.setSelectedInterests(selectedInterests)
                        navController.popBackStack()
                    },
                    viewModel = interestsViewModel
                )
            }
            composable(NavigationRoutes.NEWS_DETAIL + "/{${NavigationRoutes.NEWS_ID_PARAM}}") { backStackEntry ->
                val newsId = backStackEntry.arguments?.getString(NavigationRoutes.NEWS_ID_PARAM)
                val detailViewModel: NewsDetailViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return NewsDetailViewModel(
                                newsRepository = newsRepository
                            ) as T
                        }
                    }
                )
                NewsDetailScreen(
                    newsId = newsId,
                    onBackClick = { navController.popBackStack() },
                    viewModel = detailViewModel
                )
            }
        }
    }
}