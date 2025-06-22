package etf.ri.rma.newsfeedapp.data

import androidx.room.*
import etf.ri.rma.newsfeedapp.model.*
@Dao
interface SavedNewsDAO {

    @Transaction
    suspend fun saveNews(news: Any): Boolean {
        val newsDb = when (news) {
            is News -> news
            is NewsItem -> news.toNews()
            else -> throw IllegalArgumentException("Argument must be News or NewsItem")
        }
        val existing = getNewsByUuid(newsDb.uuid)
        if (existing != null) return false
        insertNews(newsDb)
        return true
    }

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNews(news: News): Long

    @Query("SELECT * FROM News")
    @Transaction
    suspend fun allNews(): List<NewsWithTags>

    @Query("SELECT * FROM News WHERE category = :category")
    @Transaction
    suspend fun getNewsWithCategory(category: String): List<NewsWithTags>

    @Query("SELECT * FROM News WHERE uuid = :uuid LIMIT 1")
    suspend fun getNewsByUuid(uuid: String): News?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTag(tag: Tags): Long

    @Query("SELECT * FROM Tags WHERE value = :value LIMIT 1")
    suspend fun getTagByValue(value: String): Tags?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNewsTag(crossRef: NewsTag): Long

    @Transaction
    suspend fun addTags(tags: List<String>, newsId: Int): Int {
        var newTags = 0
        for (tagValue in tags) {
            var tag = getTagByValue(tagValue)
            if (tag == null) {
                val tagId = insertTag(Tags(value = tagValue)).toInt()
                if (tagId > 0) newTags++
                tag = getTagByValue(tagValue)
            }
            if (tag != null) {
                insertNewsTag(NewsTag(newsId = newsId, tagsId = tag.id))
            }
        }
        return newTags
    }

    @Query("""
        SELECT value FROM Tags
        INNER JOIN NewsTags ON Tags.id = NewsTags.tagsId
        WHERE NewsTags.newsId = :newsId
    """)
    suspend fun getTags(newsId: Int): List<String>

    @Query("""
        SELECT News.* FROM News
        INNER JOIN NewsTags ON News.id = NewsTags.newsId
        INNER JOIN Tags ON NewsTags.tagsId = Tags.id
        WHERE Tags.value IN (:tags)
        GROUP BY News.id
        ORDER BY publishedDate DESC
    """)
    @Transaction
    suspend fun getSimilarNews(tags: List<String>): List<News>

    @Query("SELECT * FROM Tags")
    suspend fun getAllTags(): List<Tags>
}