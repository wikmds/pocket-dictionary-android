package com.example.pocketdictionary.data.remote

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("words")
    suspend fun searchWords(@Query("query") query: String): List<WordDto>

    @GET("words/{id}")
    suspend fun getWordById(@Path("id") id: Int): WordDto

    @GET("favorites/{userId}")
    suspend fun getFavorites(@Path("userId") userId: Int): List<WordDto>

    @POST("favorites")
    suspend fun addFavorite(@Body body: FavoriteRequest)

    @DELETE("favorites/{userId}/{wordId}")
    suspend fun removeFavorite(
        @Path("userId") userId: Int,
        @Path("wordId") wordId: Int
    )

    @GET("favorites/{userId}/{wordId}")
    suspend fun isFavorite(
        @Path("userId") userId: Int,
        @Path("wordId") wordId: Int
    ): Map<String, Boolean>

    @GET("history/{userId}")
    suspend fun getHistory(@Path("userId") userId: Int): List<HistoryDto>

    @POST("auth/register")
    suspend fun register(@Body body: AuthRequest): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body body: AuthRequest): AuthResponse
}