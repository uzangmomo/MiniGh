package ca.unb.mobiledev.minigh.data.remote

import ca.unb.mobiledev.minigh.data.remote.dto.SearchUsersResponseDto
import retrofit2.http.GET
import retrofit2.http.Query
import ca.unb.mobiledev.minigh.data.remote.dto.RepoDto
import retrofit2.http.Path


interface GitHubApi {

    // Example request: GET https://api.github.com/search/users?q=android
    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String
    ): SearchUsersResponseDto

    @GET("users/{username}/repos")
    suspend fun getUserRepos(
        @Path("username") username: String,
        @Query("sort") sort: String = "updated"
    ): List<RepoDto>
}
