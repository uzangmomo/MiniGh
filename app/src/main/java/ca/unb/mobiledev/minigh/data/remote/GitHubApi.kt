package ca.unb.mobiledev.minigh.data.remote

import ca.unb.mobiledev.minigh.data.remote.dto.SearchUsersResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GitHubApi {

    // Example request: GET https://api.github.com/search/users?q=android
    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String
    ): SearchUsersResponseDto
}
