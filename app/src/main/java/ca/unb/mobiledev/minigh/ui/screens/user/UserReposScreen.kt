
package ca.unb.mobiledev.minigh.ui.screens.user

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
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
            title = { Text("REPOS // $login") },
            navigationIcon = {
                //TextButton(onClick = onBack) { Text("< BACK") }
                Text(
                    text = "< BACK",
                    modifier = Modifier.padding(start = 12.dp)
                        .clickable { onBack() },
                    color = MaterialTheme.colorScheme.primary
                )
            }
        )

        when (val s = vm.state) {
            UiState.Idle -> {
                Text(
                    "Loading repos…",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            UiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Error -> {
                Text(
                    s.message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            is UiState.Success -> {
                if (s.data.isEmpty()) {
                    Text(
                        "No public repos found.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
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
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(repo.name, style = MaterialTheme.typography.titleMedium)

            repo.description?.let {
                Spacer(Modifier.height(4.dp))
                Text(it, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(Modifier.height(8.dp))
            Text(

                text = "★ ${repo.stars}   forks:${repo.forks}   lang:${repo.language ?: "?"}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}