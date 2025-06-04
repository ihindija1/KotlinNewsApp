package etf.ri.rma.newsfeedapp.screen



import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import etf.ri.rma.newsfeedapp.viewmodel.NewsFeedViewModel

@Composable
fun NewsDetailsScreen(
    navController: NavHostController,
    newsId: String
) {
    val viewModel: NewsFeedViewModel = viewModel(
        viewModelStoreOwner = LocalContext.current as ViewModelStoreOwner
    )
    val news = viewModel.allNews.collectAsState().value.firstOrNull { it.uuid == newsId }
    val similarNews by viewModel.similarNews.collectAsState()
    val imageTags by viewModel.imageTags.collectAsState()

    // Pozovi slične vijesti i tagove na početku ekrana
    LaunchedEffect(newsId) {
        viewModel.fetchSimilarStories(newsId)
        news?.imageUrl?.let { viewModel.fetchImageTags(it) }
    }

    if (news == null) {
        Text("Vijest nije pronađena :(")
        return
    }

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(
                text = news.title,
                modifier = Modifier.testTag("details_title"),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = news.snippet,
                modifier = Modifier.testTag("details_snippet"),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = news.category,
                modifier = Modifier.testTag("details_category")
            )
            Text(
                text = news.source,
                modifier = Modifier.testTag("details_source")
            )
            Text(
                text = news.publishedDate,
                modifier = Modifier.testTag("details_date")
            )
            // Tagovi slike
            Text("Tagovi slike:", modifier = Modifier.padding(vertical = 8.dp))
            if (news.imageUrl != null && imageTags.containsKey(news.imageUrl)) {
                val tags = imageTags[news.imageUrl].orEmpty().take(3)
                val rows = tags.chunked(5)

                Column {
                    rows.forEach { row ->
                        Row {
                            row.forEach { tag ->
                                Text("$tag", modifier = Modifier.padding(4.dp))
                            }
                        }
                    }
                }
            } else {
                Text("Nema tagova.")
            }
            // Slične vijesti
            Text(
                "Povezane vijesti iz iste kategorije:",
                modifier = Modifier.padding(vertical = 8.dp)
            )
            similarNews.forEachIndexed { index, related ->
                Text(
                    related.title,
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                        .clickable {
                            navController.navigate("details/${related.uuid}")
                        }
                        .testTag("related_news_title_${index + 1}")
                )
            }
            Button(
                onClick = { navController.popBackStack("home", inclusive = false) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                    .testTag("close_details_button")
            ) {
                Text("Zatvori detalje")
            }

            BackHandler {
                navController.popBackStack("home", inclusive = false)
            }

        }
    }
