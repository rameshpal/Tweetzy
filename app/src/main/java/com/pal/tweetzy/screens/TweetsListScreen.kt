package com.pal.tweetzy.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.pal.tweetzy.viewmodels.TweetsViewModel

@Composable
fun TweetsListScreen() {
    val tweetsViewModel: TweetsViewModel = hiltViewModel()
    val tweets = tweetsViewModel.tweets.collectAsState()

//    val dataList = listOf("Motivation", "Android", "Mango", "Life", "Computer")

    if (tweets.value.isEmpty()) {
        LoadingView()
    } else {
        LazyColumn {
            items(tweets.value) {
                TweetItem(it.tweet)
            }
        }
    }
}

@Composable
fun TweetItem(item: String) {
    Card(
        elevation = CardDefaults.cardElevation(5.dp),
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp, 3.dp)
            .background(Color.White)
    ) {
        Text(
            item,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(10.dp, 15.dp)
        )
    }
}