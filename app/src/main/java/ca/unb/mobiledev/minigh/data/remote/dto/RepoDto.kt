package ca.unb.mobiledev.minigh.data.remote.dto

import com.squareup.moshi.Json

data class RepoDto(
    @Json(name = "name") val name: String,
    @Json(name = "full_name") val fullName: String,
    @Json(name = "description") val description: String?,
    @Json(name = "language") val language: String?,
    @Json(name = "stargazers_count") val stars: Int,
    @Json(name = "forks_count") val forks: Int
)
