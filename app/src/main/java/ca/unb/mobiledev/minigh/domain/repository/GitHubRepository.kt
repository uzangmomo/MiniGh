package ca.unb.mobiledev.minigh.domain.repository

import ca.unb.mobiledev.minigh.domain.model.User

interface GitHubRepository {
    suspend fun searchUsers(query: String): List<User>
}