package com.pal.tweetzy.repository

import com.pal.tweetzy.api.TweetzyApi
import com.pal.tweetzy.models.Tweet
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetzyRepository @Inject constructor(private val apiCall: TweetzyApi) {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>>
        get() = _categories

    private val _tweets = MutableStateFlow<List<Tweet>>(emptyList())
    val tweets: StateFlow<List<Tweet>>
        get() = _tweets


    suspend fun getCategories(){
        val response = apiCall.getTweetsCategory()
        if (response.isSuccessful && response.body() != null) {
            response.body()?.let { _categories.emit(it) }
        }
    }

    suspend fun getTweets(category: String) {
        val response = apiCall.getTweetsByCategory("tweets[?(@.category==\"$category\")]")
        if (response.isSuccessful && response.body() != null) {
            response.body()?.let { _tweets.emit(it) }
        }
    }


}