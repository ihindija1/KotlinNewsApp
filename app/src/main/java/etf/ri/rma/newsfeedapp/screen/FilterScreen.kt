
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import etf.ri.rma.newsfeedapp.viewmodel.DateRange
import etf.ri.rma.newsfeedapp.viewmodel.NewsFeedViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter



// --- Dodaj ovu mapu i funkciju na vrh file-a ---
val categoryDisplayToApi = mapOf(
    "Politika" to "politics",
    "Sport" to "sports",
    "Nauka/tehnologija" to "tech",
    "Svijet" to "general",
    "All" to "general"
)

fun mapToApiCategory(displayCategory: String): String {
    return categoryDisplayToApi[displayCategory] ?: "general"
}
// ------------------------------------------------

@Composable
fun FilterScreen(navController: NavHostController) {
    val viewModel: NewsFeedViewModel = viewModel(
        viewModelStoreOwner = LocalActivity.current as ViewModelStoreOwner
    )
    var localCategory by remember { mutableStateOf(viewModel.selectedCategory) }
    var localStartDate by remember { mutableStateOf(viewModel.selectedDateRange?.start) }
    var localEndDate by remember { mutableStateOf(viewModel.selectedDateRange?.end) }
    val localUnwantedWords = remember { viewModel.unwantedWords.toMutableStateList() }

    var showStartPicker by rememberSaveable { mutableStateOf(false) }
    var showEndPicker by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {

        CategoryFilters(
            selectedCategory = localCategory,
            onCategorySelected = { localCategory = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        DateRangePickerSection(
            startDate = localStartDate,
            endDate = localEndDate,
            onDateSelected = { start, end ->
                localStartDate = start
                localEndDate = end
            },
            showStartPicker = { showStartPicker = true },
            showEndPicker = { showEndPicker = true }
        )

        if (showStartPicker) DatePickerDialog(
            onDismissRequest = { showStartPicker = false },
            onDateSelected = {
                localStartDate = it
                showStartPicker = false
                showEndPicker = true
            }
        )

        if (showEndPicker) DatePickerDialog(
            onDismissRequest = { showEndPicker = false },
            onDateSelected = {
                localEndDate = it
                showEndPicker = false
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        UnwantedWordsFilter(
            words = localUnwantedWords,
            onAddWord = { word ->
                if (word.isNotBlank() && !localUnwantedWords.any { it.equals(word, true) }) {
                    localUnwantedWords.add(word)
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("filter_cancel_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text("Otkaži")
            }
            Button(
                onClick = {
                    viewModel.updateFilters(
                        category = "All",
                        dateRange = null,
                        words = emptyList()
                    )
                    navController.popBackStack()
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("filter_reset_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text("Reset")
            }

            Button(
                onClick = {
                    // --- OVDJE koristi mapiranje ---
                    viewModel.updateFilters(
                        category = mapToApiCategory(localCategory),
                        dateRange = if (localStartDate != null && localEndDate != null) {
                            DateRange(
                                minOf(localStartDate!!, localEndDate!!),
                                maxOf(localStartDate!!, localEndDate!!)
                            )
                        } else null,
                        words = localUnwantedWords.toList()
                    )
                    navController.popBackStack()
                },
                modifier = Modifier
                    .weight(1f)
                    .testTag("filter_apply_button")
            ) {
                Text("Primijeni")
            }
        }
    }
}

@Composable
private fun CategoryFilters(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    val categories = listOf(
        "All" to "filter_chip_all",
        "Politika" to "filter_chip_pol",
        "Sport" to "filter_chip_spo",
        "Nauka/tehnologija" to "filter_chip_sci",
        "Umjetnost" to "filter_chip_none"
    )

    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.take(3).forEach { (cat, tag) ->
                FilterChip(selectedCategory, cat, tag, onCategorySelected)
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.drop(3).forEach { (cat, tag) ->
                FilterChip(selectedCategory, cat, tag, onCategorySelected)
            }
        }
    }
}

@Composable
private fun FilterChip(
    selected: String,
    category: String,
    testTag: String,
    onSelected: (String) -> Unit
) {
    FilterChip(
        selected = selected == category,
        onClick = { onSelected(category) },
        label = { Text(category) },
        modifier = Modifier.testTag(testTag)
    )
}
@Composable
private fun DateRangePickerSection(
    startDate: LocalDate?,
    endDate: LocalDate?,
    onDateSelected: (LocalDate?, LocalDate?) -> Unit,
    showStartPicker: () -> Unit,
    showEndPicker: () -> Unit
) {
    val dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
    val dateRangeText = remember(startDate, endDate) {
        if (startDate != null && endDate != null) {
            "${startDate.format(dateFormatter)};${endDate.format(dateFormatter)}"
        } else "Odaberite opseg datuma"
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = dateRangeText,
            modifier = Modifier
                .weight(1f)
                .testTag("filter_daterange_display")
        )
        Button(
            onClick = showStartPicker,
            modifier = Modifier.testTag("filter_daterange_button")
        ) { Text("Odaberi") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerDialog(
    onDismissRequest: () -> Unit,
    onDateSelected: (LocalDate) -> Unit
) {
    val datePickerState = rememberDatePickerState()
    DatePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(
                onClick = {
                    datePickerState.selectedDateMillis?.let {
                        onDateSelected(
                            Instant.ofEpochMilli(it)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()
                        )
                    }
                }
            ) { Text("OK") }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}
@Composable
private fun UnwantedWordsFilter(
    words: List<String>,
    onAddWord: (String) -> Unit
) {
    var currentWord by remember { mutableStateOf("") }

    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = currentWord,
                onValueChange = { currentWord = it },
                modifier = Modifier
                    .weight(1f)
                    .testTag("filter_unwanted_input")
            )
            Button(
                onClick = {
                    onAddWord(currentWord.trim())
                    currentWord = ""
                },
                modifier = Modifier.testTag("filter_unwanted_add_button")
            ) { Text("Dodaj") }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("filter_unwanted_list")
        ) {
            items(words) { word ->
                Text(word, modifier = Modifier.padding(8.dp))
            }
        }
    }
}
