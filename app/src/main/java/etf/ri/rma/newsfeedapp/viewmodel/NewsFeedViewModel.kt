package etf.ri.rma.newsfeedapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import etf.ri.rma.newsfeedapp.data.network.ImagaDAO
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

data class DateRange(val start: LocalDate, val end: LocalDate)

class NewsFeedViewModel(private val newsDao: NewsDAO = NewsDAO(),
                        private val imagaDao: ImagaDAO = ImagaDAO()) : ViewModel() {




    var selectedCategory by mutableStateOf("All")
    var selectedDateRange by mutableStateOf<DateRange?>(null)
    var unwantedWords by mutableStateOf(emptyList<String>())

    private val _allNews = MutableStateFlow<List<NewsItem>>(emptyList())
    val allNews: StateFlow<List<NewsItem>> = _allNews

    private val _similarNews = MutableStateFlow<List<NewsItem>>(emptyList())
    val similarNews: StateFlow<List<NewsItem>> = _similarNews

    private val _imageTags = MutableStateFlow<Map<String, List<String>>>(emptyMap())
    val imageTags: StateFlow<Map<String, List<String>>> = _imageTags

    fun fetchAllNews() {
        viewModelScope.launch {
            _allNews.value = newsDao.getAllStories()
        }
    }

    fun fetchTopStoriesForCategory(categories: String) {
        viewModelScope.launch {
            newsDao.getTopStoriesByCategory(categories)   // fetch i ubaci u DAO/cache
            _allNews.value = newsDao.getAllStories()      // OVO je KLJUČNO: osvježi cijelu listu!
        }
    }

    fun fetchSimilarStories(uuid: String) {
        viewModelScope.launch {
            _similarNews.value = newsDao.getSimilarStories(uuid)
        }
    }

    fun fetchImageTags(url: String?) {
        if (url.isNullOrBlank()) return
        viewModelScope.launch {
            if (!_imageTags.value.containsKey(url)) {
                val tags = imagaDao.getTags(url)
                _imageTags.value = _imageTags.value + (url to tags)
            }
        }
    }



    fun updateFilters(category: String, dateRange: DateRange?, words: List<String>) {
        selectedCategory = category
        selectedDateRange = dateRange
        unwantedWords = words
    }



}
