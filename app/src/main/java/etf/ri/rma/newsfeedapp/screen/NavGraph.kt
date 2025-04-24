package etf.ri.rma.newsfeedapp.screen



import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(navController: NavHostController) {
    // State to hold selected filters
    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
    var selectedDateRange by rememberSaveable { mutableStateOf("DD-MM-YYYY;DD-MM-YYYY") }
    var unwantedWords by rememberSaveable { mutableStateOf(listOf<String>()) }

    NavHost(navController = navController, startDestination = "/home") {
        composable("/home") {
            NewsFeedScreen(navController,
                selectedCategory = selectedCategory,
                selectedDateRange = selectedDateRange)
        }
        composable("/filters") {
            FilterScreen(
                navController = navController,
                selectedCategory = selectedCategory,
                selectedDateRange = selectedDateRange,
                onApplyFilters = { category, dateRange, words ->
                    selectedCategory = category
                    selectedDateRange = dateRange
                    unwantedWords = words
                }
            )
        }
        composable("/details/{id}") { backStackEntry ->
            val newsId = backStackEntry.arguments?.getString("id") ?: return@composable
            NewsDetailsScreen(navController, newsId)
        }
    }
}