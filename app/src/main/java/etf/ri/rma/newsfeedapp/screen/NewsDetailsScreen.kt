package etf.ri.rma.newsfeedapp.screen



import androidx.compose.ui.platform.testTag
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import etf.ri.rma.newsfeedapp.data.NewsData
import java.time.LocalDate
import java.time.format.DateTimeFormatter


@Composable
fun NewsDetailsScreen(
    navController: NavHostController,
    newsId: String
) {




    val newsItem = remember { NewsData.getAllNews().first { it.id == newsId } }
    val relatedNews = remember {
        NewsData.getAllNews()
            .filter { it.category == newsItem.category && it.id != newsId }
            .sortedBy {
                try {
                    LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                } catch (e: Exception) {
                    LocalDate.MIN
                }
            }
            .take(2)
    }



    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = newsItem.title,
            modifier = Modifier.testTag("details_title"),
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = newsItem.snippet,
            modifier = Modifier.testTag("details_snippet"),
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = newsItem.category,
            modifier = Modifier.testTag("details_category")
        )

        Text(
            text = newsItem.source,
            modifier = Modifier.testTag("details_source")
        )

        Text(
            text = newsItem.publishedDate,
            modifier = Modifier.testTag("details_date")
        )
        // Related news
        Text("Povezane vijesti iz iste kategorije:", modifier = Modifier.padding(vertical = 8.dp))
        relatedNews.forEachIndexed { index, related ->
            Text(
                related.title,
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .clickable {
                        navController.navigate("details/${related.id}")
                    }
                    .testTag("related_news_title_${index + 1}")
            )
        }


        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).testTag("details_close_button")
        ) {
            Text("Zatvori detalje")
        }
    }
}