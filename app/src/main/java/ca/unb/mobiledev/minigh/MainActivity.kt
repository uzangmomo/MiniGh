package ca.unb.mobiledev.minigh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ca.unb.mobiledev.minigh.ui.navigation.Routes
import ca.unb.mobiledev.minigh.ui.screens.search.SearchScreen
import ca.unb.mobiledev.minigh.ui.screens.user.UserReposScreen
import ca.unb.mobiledev.minigh.ui.theme.MiniGHTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MiniGHTheme {
                //Surface(color = MaterialTheme.colorScheme.background) {
                ca.unb.mobiledev.minigh.ui.components.RetroBackdrop {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Routes.SEARCH
                    ) {
                        composable(Routes.SEARCH) {
                            SearchScreen(
                                onUserClick = { login ->
                                    navController.navigate(Routes.userRepos(login))
                                }
                            )
                        }

                        composable(Routes.USER_REPOS) { backStackEntry ->
                            val login = backStackEntry.arguments?.getString("login").orEmpty()
                            UserReposScreen(login = login,
                                onBack = { navController.popBackStack()})
                        }
                    }
                }
            }
        }
    }
}
