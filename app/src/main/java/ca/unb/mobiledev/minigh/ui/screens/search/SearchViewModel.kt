package ca.unb.mobiledev.minigh.ui.screens.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ca.unb.mobiledev.minigh.domain.model.User
import ca.unb.mobiledev.minigh.domain.repository.GitHubRepository
import ca.unb.mobiledev.minigh.ui.state.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repo: GitHubRepository
) : ViewModel() {

    var query by mutableStateOf("")
        private set

    var state: UiState<List<User>> by mutableStateOf(UiState.Idle)
        private set

    fun onQueryChange(newValue: String) {
        query = newValue
    }

    fun search() {
        val q = query.trim()
        if (q.isBlank()) return

        viewModelScope.launch {
            state = UiState.Loading
            try {
                val users = repo.searchUsers(q)
                state = UiState.Success(users)
            } catch (t: Throwable) {
                state = UiState.Error(t.message ?: "Something went wrong")
            }
        }
    }
}
