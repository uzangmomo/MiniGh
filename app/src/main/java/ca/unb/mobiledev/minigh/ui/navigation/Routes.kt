package ca.unb.mobiledev.minigh.ui.navigation

object Routes {
    const val SEARCH = "search"
    const val USER_REPOS = "user/{login}"

    // helper function to build a real route string with a real login
    fun userRepos(login: String) = "user/$login"
}