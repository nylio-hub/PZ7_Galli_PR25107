package com.example.pz7_galli_pr25107.data.remote

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.pz7_galli_pr25107.BuildConfig
import java.util.concurrent.TimeUnit

/**
 * Назначение: фабрика сетевого источника — Retrofit или демо-реализация.
 * Дата создания: 24-11-2026
 * Автор создания: Участник 1
 */
object ApiFactory {

    /**
     * Создаёт реализацию RemoteApi.
     * @param baseUrl адрес REST API.
     * @return источник данных.
     */
    fun create(baseUrl: String): RemoteApi {
        if (BuildConfig.USE_MOCK_BACKEND) return MockRemoteApi()

        val client = OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
        val gson = GsonBuilder().serializeNulls().create()

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(RemoteApi::class.java)
    }
}
