package ca.unb.mobiledev.minigh.ui.screens.user

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.unb.mobiledev.minigh.domain.model.Repo
import ca.unb.mobiledev.minigh.domain.repository.GitHubRepository
import ca.unb.mobiledev.minigh.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserReposViewModel @Inject constructor(
    private val repo: GitHubRepository
) : ViewModel() {

    var state: UiState<List<Repo>> by mutableStateOf(UiState.Idle)
        private set

    fun load(username: String) {
        viewModelScope.launch {
            state = UiState.Loading
            try {
                val repos = repo.getUserRepos(username)
                state = UiState.Success(repos)
            } catch (t: Throwable) {
                state = UiState.Error(t.message ?: "Something went wrong")
            }
        }
    }
}

