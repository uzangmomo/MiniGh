package ca.unb.mobiledev.minigh.data.remote.dto

import com.squareup.moshi.Json

data class SearchUsersResponseDto(
    @Json(name = "items") val items: List<UserDto> = emptyList()
)

data class UserDto(
    @Json(name = "login") val login: String,
    @Json(name = "avatar_url") val avatarUrl: String
)