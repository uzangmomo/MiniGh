package ca.unb.mobiledev.minigh.data.repository

import ca.unb.mobiledev.minigh.data.mapper.toDomain
import ca.unb.mobiledev.minigh.data.remote.GitHubApi
import ca.unb.mobiledev.minigh.domain.model.User
import ca.unb.mobiledev.minigh.domain.repository.GitHubRepository
import javax.inject.Inject
import ca.unb.mobiledev.minigh.data.mapper.toDomain
import ca.unb.mobiledev.minigh.domain.model.Repo

class GitHubRepositoryImpl @Inject constructor(
    private val api: GitHubApi
) : GitHubRepository {

    override suspend fun searchUsers(query: String): List<User> {
        return api.searchUsers(query).items.map { it.toDomain() }
    }

    override suspend fun getUserRepos(username: String): List<Repo> {
        return api.getUserRepos(username).map { it.toDomain() }
    }
}