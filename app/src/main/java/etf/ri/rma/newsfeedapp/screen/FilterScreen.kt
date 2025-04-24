package etf.ri.rma.newsfeedapp.screen


import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import etf.ri.rma.newsfeedapp.model.SortOrder
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.ui.platform.testTag
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable


fun FilterScreen(
    navController: NavHostController,
    selectedCategory: String,
    selectedDateRange: String,
    onApplyFilters: (String, String, List<String>) -> Unit
) {
    var currentCategory by rememberSaveable { mutableStateOf(selectedCategory) }
    var currentDateRange by rememberSaveable { mutableStateOf(selectedDateRange) }
    var unwantedWords by rememberSaveable { mutableStateOf(listOf<String>()) }
    var unwantedWordInput by rememberSaveable { mutableStateOf("") }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        NewsCategoryFilter(
            selectedCategory = currentCategory,
            onCategorySelected = { category -> currentCategory = category },
            sortOrder = null,
            onSortOrderChanged = {},
            onMoreFiltersClicked = {}
        )

        Text("Odaberi datum: $currentDateRange", modifier = Modifier.padding(vertical = 8.dp))
        Button(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth().testTag("filter_daterange_button")
        ) {
            Text("Odaberi datum")
        }

        if (showDatePicker) {
            val dateRangePickerState = rememberDateRangePickerState()
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    Button(onClick = {
                        val startDate = dateRangePickerState.selectedStartDateMillis
                        val endDate = dateRangePickerState.selectedEndDateMillis
                        if (startDate != null && endDate != null) {
                            currentDateRange = "${formatDate(startDate)};${formatDate(endDate)}"
                        }
                        showDatePicker = false
                    }) {
                        Text("Potvrdi")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDatePicker = false }) {
                        Text("Otkaži")
                    }
                }
            ) {
                DateRangePicker(state = dateRangePickerState)
            }
        }

        TextField(
            value = unwantedWordInput,
            onValueChange = { unwantedWordInput = it },
            label = { Text("Dodaj neželjenu riječ") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).testTag("filter_unwanted_input")
        )

        Button(
            onClick = {
                if (unwantedWordInput.isNotBlank() && unwantedWords.none { it.equals(unwantedWordInput, ignoreCase = true) }) {
                    unwantedWords = unwantedWords + unwantedWordInput
                    unwantedWordInput = ""
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("filter_unwanted_add_button")
        ) {
            Text("Dodaj riječ")
        }

        Column(modifier = Modifier.testTag("filter_unwanted_list")) {
            unwantedWords.forEach { word ->
                Text(word, modifier = Modifier.padding(vertical = 4.dp))
            }
        }

        Button(
            onClick = {
                onApplyFilters(currentCategory, currentDateRange, unwantedWords)
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth().testTag("filter_apply_button")
        ) {
            Text("Primijeni filtere")
        }
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .testTag("filter_cancel_button")
        ) {
            Text("Otkaži")
        }
    }
}
fun formatDate(timestamp: Long): String {
    val sdf = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
    return sdf.format(timestamp)
}