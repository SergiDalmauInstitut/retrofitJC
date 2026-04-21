package campalans.m8.retrofitjc.data.service

import campalans.m8.retrofitjc.Constants
import campalans.m8.retrofitjc.domain.model.newApi.Post
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface NewApiService {
    @GET(Constants.NEWAPI_POSTS_PATH)
    suspend fun getAllPosts(): List<Post>

    @POST(Constants.NEWAPI_POSTS_PATH)
    suspend fun addNewPost(@Body post: Post): Response<Post>

    @DELETE("${Constants.NEWAPI_POSTS_PATH}/{id}")
    suspend fun deletePost(@Path("id") postId: Int): Response<Unit>
}