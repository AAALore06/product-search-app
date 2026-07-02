package com.example.busquedadeproductos.di

import com.example.busquedadeproductos.data.remote.api.ApiService
import com.example.busquedadeproductos.domain.repository.ProductRepository
import com.example.busquedadeproductos.domain.usecase.SearchProductUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("https://shoppapp.liverpool.com.mx/")
            .addConverterFactory(GsonConverterFactory.create()
            ).build()
    }

    @Provides
    @Singleton
    fun providesSearchProductUseCase(
        repository: ProductRepository
    ): SearchProductUseCase{
        return SearchProductUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideApiService(
        retrofit: Retrofit
    ): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}
