package etf.ri.rma.newsfeedapp.screen
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Card

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import etf.ri.rma.newsfeedapp.R

@Composable
fun FeaturedNewsCard(newsItem: NewsItem,onClick:()->Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Image(
                painter = painterResource(id = R.drawable.rma),
                contentDescription = "image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Crop
            )

            Text(newsItem.title, fontWeight = FontWeight.Bold, maxLines = 2)
            Text(newsItem.snippet, maxLines = 3)
            Text("${newsItem.source} • ${newsItem.publishedDate}")
        }
    }
}