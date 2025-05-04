package etf.ri.rma.newsfeedapp.screen


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.model.NewsItem
import androidx.compose.foundation.layout.size

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import etf.ri.rma.newsfeedapp.R


@Composable
fun StandardNewsCard(newsItem: NewsItem,onClick:()->Unit={}) {
    Card(modifier = Modifier.
    fillMaxWidth()
    .clickable(onClick=onClick)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            Image(
                painter = painterResource(id = R.drawable.rma),
                contentDescription = "image",
                modifier = Modifier
                    .size(64.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(newsItem.title, maxLines = 2)
                Text(newsItem.snippet, maxLines = 3)
                Text("${newsItem.source} • ${newsItem.publishedDate}")
            }
        }
    }
}
