package com.pal.tweetzy.api

import com.pal.tweetzy.models.Tweet
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers

interface TweetzyApi {

    @GET("689317f47b4b8670d8ae83d7?meta=false")
    suspend fun getAllTweets(): Response<List<Tweet>>

    @GET("689317f47b4b8670d8ae83d7?meta=false")
    @Headers("X-JSON-Path:tweets..category")
    suspend fun getTweetsCategory(): Response<List<String>>

    @GET("689317f47b4b8670d8ae83d7?meta=false")
    suspend fun getTweetsByCategory(@Header("X-JSON-Path") category: String): Response<List<Tweet>>


}