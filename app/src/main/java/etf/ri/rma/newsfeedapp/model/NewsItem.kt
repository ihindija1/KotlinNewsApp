package etf.ri.rma.newsfeedapp.model

import etf.ri.rma.newsfeedapp.data.SavedNewsDAO
import java.util.UUID

data class NewsItem(
    val uuid: String=UUID.randomUUID().toString(),
    val title: String,
    val snippet: String,
    val imageUrl: String?,
    val category: String,
    var isFeatured: Boolean,
    val source: String,
    val publishedDate: String,
    val imageTags: ArrayList<String> = arrayListOf()


)

fun NewsItem.toNews(): News = News(
    uuid = uuid,
    title = title,
    snippet = snippet,
    imageUrl = imageUrl,
    category = category,
    isFeatured = isFeatured,
    source = source,
    publishedDate = publishedDate
)
fun NewsWithTags.toNewsItem(): NewsItem = NewsItem(
    uuid = news.uuid,
    title = news.title,
    snippet = news.snippet ?: "",
    imageUrl = news.imageUrl,
    category = news.category,
    isFeatured = news.isFeatured,
    source = news.source,
    publishedDate = news.publishedDate,
    imageTags = ArrayList(imageTags.map { it.value })
)

