package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import androidx.compose.foundation.lazy.items
import androidx.navigation.NavHostController

@Composable
fun NewsList(newsItems: List<NewsItem>,navController:NavHostController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("news_list"),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(newsItems, key = { it.id }) { news ->
            if (news.isFeatured) {
                FeaturedNewsCard(newsItem = news,onClick={ navController.navigate("/details/${news.id}")})
            } else {
                StandardNewsCard(newsItem = news,onClick = {
                    navController.navigate("/details/${news.id}")})
            }
        }
    }
}