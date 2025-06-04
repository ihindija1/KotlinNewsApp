package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun NewsList(
    news: List<NewsItem>,
    onNewsClick: (NewsItem) -> Unit
) {
    LazyColumn(modifier = Modifier.testTag("news_list")) {
        if (news.isEmpty()) {
            item {
                MessageCard("Nema pronađenih vijesti u odabranoj kategoriji.")
            }
        } else {
            items(news.sortedByDescending { it.isFeatured }, key = { it.uuid }) { item ->
                if (item.isFeatured) {
                    FeaturedNewsCard(
                        newsItem = item,
                        onClick = { onNewsClick(item) }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                } else {
                    StandardNewsCard(
                        newsItem = item,
                        onClick = { onNewsClick(item) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

            }
        }
    }
}