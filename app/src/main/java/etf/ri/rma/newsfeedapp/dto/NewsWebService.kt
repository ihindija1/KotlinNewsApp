
package etf.ri.rma.newsfeedapp.dto

import com.google.gson.annotations.SerializedName
import etf.ri.rma.newsfeedapp.model.NewsItem

data class NewsResponse(
    @SerializedName("data") val articles: List<NewsArticle>
)

data class NewsArticle(
    @SerializedName("uuid") val uuid: String,
    @SerializedName("title") val title: String?,
    @SerializedName("snippet") val snippet: String?,
    @SerializedName("image_url") val imageUrl: String?,  // promijenjeno u image_url
    @SerializedName("categories") val categories: List<String>?,
    @SerializedName("source") val source: String?,
    @SerializedName("published_at") val publishedDate: String? // promijenjeno u published_at
)

fun NewsArticle.toNewsItem(): NewsItem {
    return NewsItem(
        uuid = this.uuid,
        title = this.title ?: "N/A",
        snippet = this.snippet ?: "No snippet available",
        imageUrl = this.imageUrl,
        category = this.categories?.firstOrNull() ?: "general",
        isFeatured = false,
        source = this.source ?: "Unknown",
        publishedDate = this.publishedDate ?: "",
        imageTags = arrayListOf()
    )
}
