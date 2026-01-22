package ca.unb.mobiledev.minigh.ui.screens.user

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import ca.unb.mobiledev.minigh.domain.model.Repo
import ca.unb.mobiledev.minigh.ui.state.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserReposScreen(
    login: String,
    onBack: () -> Unit,
    vm: UserReposViewModel = hiltViewModel()
) {
    LaunchedEffect(login) {
        if (login.isNotBlank()) vm.load(login)
    }

    Column(Modifier.fillMaxSize()) {

        TopAppBar(
            title = { Text("Repos for $login") },
            navigationIcon = {
                TextButton(onClick = onBack) {
                    Text("Back")
                }
            }
        )

        when (val s = vm.state) {
            UiState.Idle -> Text("Idle…", modifier = Modifier.padding(16.dp))
            UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is UiState.Error -> Text(
                s.message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp)
            )
            is UiState.Success -> {
                if (s.data.isEmpty()) {
                    Text("No public repos found.", modifier = Modifier.padding(16.dp))
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(s.data) { repo ->
                            RepoRow(repo)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RepoRow(repo: Repo) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(repo.name, style = MaterialTheme.typography.titleMedium)
            repo.description?.let {
                Spacer(Modifier.height(4.dp))
                Text(it, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "★ ${repo.stars}   Forks: ${repo.forks}   ${repo.language ?: ""}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
