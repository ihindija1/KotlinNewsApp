
package etf.ri.rma.newsfeedapp.screen


import android.annotation.SuppressLint
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState


import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.viewmodel.NewsFeedViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

val categoryDisplayToApi = mapOf(
    "Politika" to "politics",
    "Sport" to "sports",
    "Nauka/tehnologija" to "tech",
    "Svijet" to "general",
    "All" to "general"
)

fun mapToApiCategory(displayCategory: String): String {
    return categoryDisplayToApi[displayCategory] ?: "general"
}

@SuppressLint("SuspiciousIndentation")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(navController: NavHostController) {
    val viewModel: NewsFeedViewModel = viewModel(
        viewModelStoreOwner = LocalActivity.current as ViewModelStoreOwner
    )
    val news = viewModel.allNews.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.fetchAllNews()
    }

    Column(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxSize()
            .background(Color(0xFFBBDEFB))
    ) {
        Column(modifier = Modifier.padding(horizontal = 8.dp)) {
            CategoryFilters(
                selectedCategory = viewModel.selectedCategory,
                onCategorySelected = { cat ->
                    viewModel.selectedCategory = cat
                    if (cat == "All") {
                        viewModel.fetchAllNews()
                    } else {
                        val apiCat = mapToApiCategory(cat)
                        viewModel.fetchTopStoriesForCategory(apiCat)
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.navigate("filters") },
                modifier = Modifier
                    .testTag("filter_chip_more")
            ) {
                Text("Više filtera ...")
            }
        }

        NewsList(
            news = applyFilters(news, viewModel),
            onNewsClick = { newsItem ->
                navController.navigate("details/${newsItem.uuid}")
            }
        )
    }
}
private fun applyFilters(news: List<NewsItem>, viewModel: NewsFeedViewModel): List<NewsItem> {
    val apiCategory = mapToApiCategory(viewModel.selectedCategory)
    return news.filter { item ->
        (viewModel.selectedCategory == "All" || item.category == apiCategory) &&
                (viewModel.selectedDateRange?.let { range ->
                    val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    val itemDate = LocalDate.parse(item.publishedDate, formatter)
                    !itemDate.isBefore(range.start) && !itemDate.isAfter(range.end)
                } ?: true) &&
                viewModel.unwantedWords.none { word ->
                    item.title.contains(word, ignoreCase = true) ||
                            item.snippet.contains(word, ignoreCase = true)
                }
    }
}
