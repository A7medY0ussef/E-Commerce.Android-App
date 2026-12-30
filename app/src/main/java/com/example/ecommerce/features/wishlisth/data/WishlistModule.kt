package com.example.ecommerce.features.wishlisth.data

import com.example.ecommerce.features.wishlisth.domain.WishlistRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit

@Module
@InstallIn(SingletonComponent::class)
object WishlistModule {

    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit): WishlistApi =
        retrofit.create(WishlistApi::class.java)

    @Provides
    @Singleton
    fun provideRepository(impl: WishlistRepositoryImpl): WishlistRepository = impl
}