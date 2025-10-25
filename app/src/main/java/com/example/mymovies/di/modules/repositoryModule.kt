package com.example.mymovies.di.modules

import com.example.mymovies.Reposatory.MediaRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { MediaRepository(get()) }
}
