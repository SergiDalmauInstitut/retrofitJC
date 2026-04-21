package campalans.m8.retrofitjc.data.service

import campalans.m8.retrofitjc.Constants
import campalans.m8.retrofitjc.domain.model.football.LeagueList
import retrofit2.http.GET

interface LeagueService {
    @GET(Constants.FOOTBALL_LEAGUES_PATH)
    suspend fun getAllLeagues(): LeagueList

}