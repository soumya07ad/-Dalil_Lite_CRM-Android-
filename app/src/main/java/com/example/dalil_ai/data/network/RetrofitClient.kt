package com.example.dalil_ai.data.network

import com.example.dalil_ai.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Singleton object that provides configured Retrofit client and API service.
 * Handles API key injection via Authorization header.
 */
object RetrofitClient {
    
    private const val BASE_URL = "https://api.usedalil.ai/rest/"
    
    /**
     * Authorization interceptor that adds Bearer token to all requests.
     * The API key comes from BuildConfig.DALIL_API_KEY which is injected at build time.
     */
    private val authInterceptor = Interceptor { chain ->
        val originalRequest = chain.request()
        val requestWithAuth = originalRequest.newBuilder()
            .header("Authorization", "Bearer ${BuildConfig.DALIL_API_KEY}")
            .build()
        chain.proceed(requestWithAuth)
    }
    
    /**
     * Logging interceptor for debugging network requests/responses.
     * Only logs in debug builds.
     */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }
    
    /**
     * OkHttp client with interceptors for auth and logging.
     */
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    /**
     * Moshi instance for JSON serialization/deserialization.
     * Configured with Kotlin support.
     */
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()
    
    /**
     * Retrofit instance configured with base URL, Moshi converter, and OkHttp client.
     */
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    
    /**
     * Singleton instance of DalilApiService.
     * Use this to make API calls throughout the app.
     */
    val apiService: DalilApiService = retrofit.create(DalilApiService::class.java)
}
