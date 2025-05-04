package etf.ri.rma.newsfeedapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.time.LocalDate

data class DateRange(val start: LocalDate, val end: LocalDate)

class NewsFeedViewModel : ViewModel() {
    var selectedCategory by mutableStateOf("All")
    var selectedDateRange by mutableStateOf<DateRange?>(null)
    var unwantedWords by mutableStateOf(emptyList<String>())

    fun updateFilters(category: String, dateRange: DateRange?, words: List<String>) {
        selectedCategory = category
        selectedDateRange = dateRange
        unwantedWords = words
    }
}
