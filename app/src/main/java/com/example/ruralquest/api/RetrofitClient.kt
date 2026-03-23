package com.example.ruralquest.api

import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    // Using localhost via USB (requires: adb reverse tcp:5002 tcp:5002)
    // Alternatively, use "http://10.0.2.2:5001/" for Android Emulator
    const val BASE_URL = "http://localhost:5001/"




    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor { chain ->
            val original: Request = chain.request()
            // Force connection close to prevent 'unexpected end of stream' with Flask dev server over adb reverse
            val request: Request = original.newBuilder()
                .header("Connection", "close")
                .build()
            chain.proceed(request)
        }
        .build()

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
