package etf.ri.rma.newsfeedapp.data.network




import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.BuildConfig
import etf.ri.rma.newsfeedapp.data.RetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.dto.toNewsItem
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class NewsDAO(
    private var apiService: NewsApiService = RetrofitInstance.api
) {
    private val categoryCache = mutableMapOf<String, Pair<Long, List<NewsItem>>>()
    private val similarNewsCache = mutableMapOf<String, Pair<Long, List<NewsItem>>>()
    private val fetchedNews = mutableMapOf<String, NewsItem>() // uuid -> NewsItem

    companion object {
        private const val CACHE_VALIDITY_MS = 30_000L
    }

    /**
     * Uvijek vraća TAČNO 3 vijesti za kategoriju (ili manje ako nema više),
     * bilo iz keša, bilo s weba.
     */
    suspend fun getTopStoriesByCategory(categories: String): List<NewsItem> {
        if (BuildConfig.PORTFOLIO_DEMO) {
            return getAllStories().filter { it.category.equals(categories, ignoreCase = true) }.take(3)
        }
        return withContext(Dispatchers.IO) {
            val currentTime = System.currentTimeMillis()
            categoryCache[categories]?.let { (timestamp, cachedNews) ->
                if (currentTime - timestamp < CACHE_VALIDITY_MS) {
                    return@withContext cachedNews.take(3)
                }
            }
            val response = apiService.getTopStoriesByCategory(category = categories)
            if (response.articles.isNotEmpty()) {
                val newItems = response.articles.map { it.toNewsItem() }
                    .distinctBy { it.uuid }
                    .take(3)
                newItems.forEach { fetchedNews[it.uuid] = it }

                fetchedNews.values.forEach { it.isFeatured = false }
                newItems.forEach { fetchedNews[it.uuid]?.isFeatured = true }
                categoryCache[categories] = currentTime to newItems
                return@withContext newItems
            } else {
                // fallback: max 3 from memory
                return@withContext fetchedNews.values.filter { it.category == categories }.take(3)
            }
        }


    }

    /**
     * Vrati 2 najsličnije vijesti iz iste kategorije.
     * Bacanje izuzetka ako uuid nije validan.
     */
    suspend fun getSimilarStories(uuid: String): List<NewsItem> {
        if (BuildConfig.PORTFOLIO_DEMO) {
            val stories = getAllStories()
            val current = stories.firstOrNull { it.uuid == uuid } ?: return emptyList()
            return stories.filter { it.uuid != uuid && it.category == current.category }.take(2)
        }
        return withContext(Dispatchers.IO) {
            // Validacija UUID-a
            try {
                UUID.fromString(uuid)
            } catch (e: Exception) {
                throw InvalidUUIDException()
            }

            val currentTime = System.currentTimeMillis()

            similarNewsCache[uuid]?.let { (timestamp, cachedNews) ->
                if (currentTime - timestamp < CACHE_VALIDITY_MS) {
                    return@withContext cachedNews.take(2)
                }
            }

            val response = apiService.getSimilarStories(uuid = uuid)
            if (response.isSuccessful) {
                val articles = response.body()?.articles.orEmpty()
                val newsItems = articles.map { it.toNewsItem() }
                    .distinctBy { it.uuid }
                    .take(2)
                newsItems.forEach {
                    if (!fetchedNews.containsKey(it.uuid)) fetchedNews[it.uuid] = it
                }
                similarNewsCache[uuid] = currentTime to newsItems
                return@withContext newsItems
            } else {
                return@withContext emptyList()
            }
        }
    }

    /**
     * Prvi poziv puni fetchedNews iz NewsData.getAllNews().
     */
    fun getAllStories(): List<NewsItem> {
        if (fetchedNews.isEmpty()) {
            NewsData.getAllNews().forEach { fetchedNews[it.uuid] = it }
        }
        return fetchedNews.values.toList()
    }

    fun setApiService(api: NewsApiService) {
        this.apiService = api
    }
}
