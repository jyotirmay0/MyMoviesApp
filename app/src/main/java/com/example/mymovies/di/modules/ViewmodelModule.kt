package com.example.mymovies.di.modules

import com.example.mymovies.viewmodel.DetailsViewModel
import com.example.mymovies.viewmodel.HomeViewModel
import org.koin.core.module.dsl.viewModel


import org.koin.dsl.module

val viewModelModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { DetailsViewModel(get()) }
}
