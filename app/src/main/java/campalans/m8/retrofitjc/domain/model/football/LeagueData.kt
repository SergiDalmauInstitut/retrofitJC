package campalans.m8.retrofitjc.domain.model.football

data class LeagueData(
    val id: String,
    val name: String,
    val slug: String,
    val abbr: String,
    val logos: LeagueLogo
)