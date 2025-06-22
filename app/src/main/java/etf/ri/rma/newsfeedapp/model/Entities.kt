package etf.ri.rma.newsfeedapp.model


import androidx.room.*

@Entity(tableName = "News",
    indices = [Index(value = ["uuid"], unique = true)])

data class News(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "uuid") val uuid: String,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "category") val category: String,
    @ColumnInfo(name = "source") val source: String,
    @ColumnInfo(name = "publishedDate") val publishedDate: String,
    val snippet: String? = null,
    val imageUrl: String? = null,
    val isFeatured: Boolean = false
)

@Entity(tableName = "Tags")
data class Tags(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val value: String
)

@Entity(
    tableName = "NewsTags",
    indices = [
        Index(value = ["newsId"]),
        Index(value = ["tagsId"])
    ]
)
data class NewsTag(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val newsId: Int,
    val tagsId: Int
)

data class NewsWithTags(
    @Embedded val news: News,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = NewsTag::class,
            parentColumn = "newsId",
            entityColumn = "tagsId"
        )
    )
    val imageTags: List<Tags>
)