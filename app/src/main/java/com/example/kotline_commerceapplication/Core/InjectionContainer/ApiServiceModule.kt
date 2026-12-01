package com.example.kotline_commerceapplication.Core.InjectionContainer

import com.example.kotline_commerceapplication.Core.Interceptor.AppInterceptor
import com.example.kotline_commerceapplication.Data.DataSource.AuthApiService
import com.example.kotline_commerceapplication.Data.DataSource.CategoriesApiService
import com.example.kotline_commerceapplication.Data.DataSource.ForgetPasswordDataSource
import com.example.kotline_commerceapplication.Data.DataSource.OTPApiService
import com.example.kotline_commerceapplication.Data.DataSource.ProductsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiServiceModule {
    @Provides
    @Singleton
    fun provideInterceptor(
        appInterceptor: AppInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder().addInterceptor(appInterceptor).build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://accessories-eshop.runasp.net/api/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideAuthApiService(
        retrofit: Retrofit
    ): AuthApiService {
        return retrofit.create<AuthApiService>(AuthApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideForgetPasswordApiService(
        retrofit: Retrofit
    ): ForgetPasswordDataSource {
        return retrofit.create<ForgetPasswordDataSource>(ForgetPasswordDataSource::class.java)
    }

    @Provides
    @Singleton
    fun provideOtpApiService(
        retrofit: Retrofit
    ): OTPApiService {
        return retrofit.create<OTPApiService>(OTPApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideProductApiService(
        retrofit: Retrofit
    ): ProductsApiService {
        return retrofit.create<ProductsApiService>(ProductsApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideCategories(
        retrofit: Retrofit
    ): CategoriesApiService {
        return retrofit.create<CategoriesApiService>(CategoriesApiService::class.java)
    }
}