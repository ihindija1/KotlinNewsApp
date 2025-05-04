
package etf.ri.rma.newsfeedapp.screen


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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.viewmodel.NewsFeedViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsFeedScreen(navController: NavHostController) {
    val viewModel: NewsFeedViewModel = viewModel(
        viewModelStoreOwner = LocalActivity.current as ViewModelStoreOwner  // Get activity-safe reference
    )

        Column(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxSize()
                .background(Color(0xFFBBDEFB))
        ) {

            Column(modifier = Modifier.padding(horizontal = 8.dp)) {
                CategoryFilters(
                    selectedCategory = viewModel.selectedCategory,
                    onCategorySelected = { viewModel.selectedCategory = it }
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
                news = applyFilters(NewsData.getAllNews(), viewModel),
                onNewsClick = { newsItem ->
                    navController.navigate("details/${newsItem.id}")
                }
            )
        }
    }


private fun applyFilters(news: List<NewsItem>, viewModel: NewsFeedViewModel): List<NewsItem> {
    return news.filter { item ->

        (viewModel.selectedCategory == "All" || item.category == viewModel.selectedCategory) &&


                (viewModel.selectedDateRange?.let { range ->
                    val itemDate = LocalDate.parse(item.publishedDate)
                    !itemDate.isBefore(range.start) && !itemDate.isAfter(range.end)
                } ?: true) &&

                viewModel.unwantedWords.none { word ->
                    item.title.contains(word, ignoreCase = true) ||
                            item.snippet.contains(word, ignoreCase = true)
                }
    }
}



