package ca.unb.mobiledev.minigh.data.mapper

import ca.unb.mobiledev.minigh.data.remote.dto.RepoDto
import ca.unb.mobiledev.minigh.domain.model.Repo

fun RepoDto.toDomain(): Repo {
    return Repo(
        name = name,
        fullName = fullName,
        description = description,
        language = language,
        stars = stars,
        forks = forks
    )
}