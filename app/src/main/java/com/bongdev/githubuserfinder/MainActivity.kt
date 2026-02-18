package com.bongdev.githubuserfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bongdev.githubuserfinder.data.remote.RetrofitInstance
import com.bongdev.githubuserfinder.repository.GithubRepository
import com.bongdev.githubuserfinder.ui.screen.SearchScreen
import com.bongdev.githubuserfinder.ui.screen.UserScreen
import com.bongdev.githubuserfinder.ui.theme.GitHubUserFinderTheme
import com.bongdev.githubuserfinder.viewmodel.GithubViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<GithubViewModel> {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repo = GithubRepository(RetrofitInstance.api)
                return GithubViewModel(repo) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()
            val uiState by viewModel.uiState.collectAsState()

            NavHost(navController, startDestination = "search") {

                composable("search") {
                    SearchScreen { username ->
                        viewModel.searchUser(username)
                        navController.navigate("user")
                    }
                }

                composable("user") {
                    UserScreen(uiState)
                }
            }
        }
    }
}
