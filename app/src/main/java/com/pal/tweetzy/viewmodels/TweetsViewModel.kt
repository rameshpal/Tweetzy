package com.pal.tweetzy.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pal.tweetzy.models.Tweet
import com.pal.tweetzy.repository.TweetzyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TweetsViewModel @Inject constructor(
    private val repository: TweetzyRepository,
    val savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    val tweets: StateFlow<List<Tweet>>
        get() = repository.tweets

    init {
        val category = savedStateHandle.get<String>("category") ?: "motivation"
        viewModelScope.launch {
            repository.getTweets(category)
        }
    }

}