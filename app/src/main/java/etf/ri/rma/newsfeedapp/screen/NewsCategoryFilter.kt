package etf.ri.rma.newsfeedapp.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import etf.ri.rma.newsfeedapp.model.SortOrder


@Composable
fun NewsCategoryFilter(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    sortOrder: SortOrder?,
    onSortOrderChanged: (SortOrder?) -> Unit,
    onMoreFiltersClicked: () -> Unit
) {
    val categories = listOf(
        "Sve" to "filter_chip_all",
        "Politika" to "filter_chip_pol",
        "Sport" to "filter_chip_spo",
        "Nauka/tehnologija" to "filter_chip_sci",
        "Umjetnost" to "filter_chip_none"
    )

    Column {

        LazyRow(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { (name, tag) ->
                FilterChip(
                    selected = selectedCategory == name,
                    onClick = { if (selectedCategory != name) onCategorySelected(name) },
                    label = {
                        Text(
                            name,
                            color = if (selectedCategory == name)
                                MaterialTheme.colorScheme.onPrimary
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    },
                    modifier = Modifier.testTag(tag),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
            item {
                FilterChip(
                    selected = false,
                    onClick = { onMoreFiltersClicked() },
                    label = { Text("Više filtera...") },
                    modifier = Modifier.testTag("filter_chip_more"),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        }

    }


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = sortOrder == SortOrder.ASCENDING,
                onClick = {
                    onSortOrderChanged(
                        if (sortOrder == SortOrder.ASCENDING) null else SortOrder.ASCENDING
                    )
                },
                label = { Text("Izvor A-Z") },
                modifier = Modifier.testTag("sort_chip_source_asc"),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )

            FilterChip(
                selected = sortOrder == SortOrder.DESCENDING,
                onClick = {
                    onSortOrderChanged(
                        if (sortOrder == SortOrder.DESCENDING) null else SortOrder.DESCENDING
                    )
                },
                label = { Text("Izvor Z-A") },
                modifier = Modifier.testTag("sort_chip_source_desc"),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    }

