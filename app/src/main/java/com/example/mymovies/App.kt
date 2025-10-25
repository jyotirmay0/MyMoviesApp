package com.example.mymovies


import android.app.Application
import com.example.mymovies.di.modules.networkModule
import com.example.mymovies.di.modules.repositoryModule
import com.example.mymovies.di.modules.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyMoviesApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyMoviesApp)
            modules(listOf(networkModule, repositoryModule, viewModelModule))
        }
    }
}

