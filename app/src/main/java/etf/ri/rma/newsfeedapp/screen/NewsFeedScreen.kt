package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.runtime.saveable.rememberSaveable
import etf.ri.rma.newsfeedapp.data.NewsData

import androidx.compose.ui.graphics.Color

@Composable
fun NewsFeedScreen() {
    val allNews = remember { NewsData.getAllNews() }
    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }

    val filteredNews = allNews.filter {
        selectedCategory == "Sve" || it.category == selectedCategory
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFBBDEFB))
            .padding(8.dp)
    ){
        NewsCategoryFilter(
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        if (filteredNews.isEmpty()) {
            MessageCard("Nema pronađenih vijesti u kategoriji $selectedCategory")
        } else {
            NewsList(newsItems = filteredNews)
        }
    }
}