package ca.unb.mobiledev.minigh.domain.repository

import ca.unb.mobiledev.minigh.domain.model.User
import ca.unb.mobiledev.minigh.domain.model.Repo
interface GitHubRepository {
    suspend fun searchUsers(query: String): List<User>
    suspend fun getUserRepos(username: String): List<Repo>

}