package com.pal.tweetzy.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.pal.tweetzy.R
import com.pal.tweetzy.viewmodels.CategoryViewModel

@Composable
fun CategoryScreen(onClick: (String) -> Unit) {
    val categoryViewModel: CategoryViewModel = hiltViewModel()
    val categories = categoryViewModel.categories.collectAsState()

//    val dataList = listOf("Motivation", "Android", "Mango", "Life", "Computer")

    if (categories.value.isEmpty()) {
        LoadingView()
    } else {
        LazyVerticalGrid(
            GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(10.dp)
        ) {
            items(categories.value.distinct()) {
                CategoryItem(it, onClick)
            }
        }
    }
}

@Composable
fun CategoryItem(categoryName: String, onClick: (category: String) -> Unit) {
    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, color = Color(0xFFEEEEEE))
            .size(160.dp)
            .paint(
                painter = painterResource(R.drawable.wave_haikei),
                contentScale = ContentScale.Crop
            )
            .clickable {
                onClick(categoryName)
            }
    ) {
        Text(
            categoryName,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .padding(7.dp,10.dp,7.dp,40.dp)
        )
    }
}