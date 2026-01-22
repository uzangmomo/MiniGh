package ca.unb.mobiledev.minigh.data.mapper

import ca.unb.mobiledev.minigh.data.remote.dto.UserDto
import ca.unb.mobiledev.minigh.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        login = login,
        avatarUrl = avatarUrl
    )
}