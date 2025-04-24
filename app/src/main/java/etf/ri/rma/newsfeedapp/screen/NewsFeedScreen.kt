package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.runtime.saveable.rememberSaveable
import etf.ri.rma.newsfeedapp.data.NewsData

import androidx.compose.ui.graphics.Color
import etf.ri.rma.newsfeedapp.model.SortOrder
import androidx.navigation.NavHostController

@Composable
fun NewsFeedScreen(navController: NavHostController,
                   selectedCategory: String,
                   selectedDateRange: String
){
    val allNews = remember { NewsData.getAllNews() }
    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
    var sortOrder by rememberSaveable { mutableStateOf<SortOrder?>(null) }


    val filteredNews = allNews.filter {
        selectedCategory == "Sve" || it.category == selectedCategory
    }

    val sortedNews = when (sortOrder) {
        SortOrder.ASCENDING -> filteredNews.sortedBy { it.source }
        SortOrder.DESCENDING -> filteredNews.sortedByDescending { it.source }
        null -> filteredNews
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFBBDEFB))
            .padding(8.dp)
    ) {

        NewsCategoryFilter(
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it },
            sortOrder = sortOrder,
            onSortOrderChanged = { sortOrder = it },
            onMoreFiltersClicked = {
                navController.navigate("/filters")
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (sortedNews.isEmpty()) {
            MessageCard("Nema pronađenih vijesti u kategoriji $selectedCategory")
        } else {
            NewsList(newsItems = sortedNews,navController=navController)
        }
    }
}