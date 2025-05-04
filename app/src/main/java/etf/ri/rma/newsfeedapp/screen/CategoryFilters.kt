package etf.ri.rma.newsfeedapp.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun CategoryFilters(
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

    Column(modifier = Modifier.padding(horizontal = 8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.take(3).forEach { (cat, tag) ->
                CategoryChip(selectedCategory, cat, tag, onCategorySelected)
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.drop(3).forEach { (cat, tag) ->
                CategoryChip(selectedCategory, cat, tag, onCategorySelected)
            }
        }
    }
}

@Composable
private fun CategoryChip(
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
