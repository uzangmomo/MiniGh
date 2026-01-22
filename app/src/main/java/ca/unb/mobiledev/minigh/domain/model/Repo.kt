package ca.unb.mobiledev.minigh.domain.model

data class Repo(
    val name: String,
    val fullName: String,
    val description: String?,
    val language: String?,
    val stars: Int,
    val forks: Int
)
