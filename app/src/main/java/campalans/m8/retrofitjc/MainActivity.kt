package campalans.m8.retrofitjc

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import campalans.m8.retrofitjc.data.service.LeagueService
import campalans.m8.retrofitjc.data.service.NewApiService
import campalans.m8.retrofitjc.domain.model.football.LeagueList
import campalans.m8.retrofitjc.domain.model.newApi.Post
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitJCTheme {
                /*
                var leagues: LeagueList by remember { mutableStateOf(LeagueList(false, listOf())) }

                getLeagues { result ->
                    leagues = result
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(Modifier.padding(innerPadding),
                        leagues = leagues)
                }
                 */
                var posts: List<Post> by remember { mutableStateOf(listOf()) }

                val nouPost = Post(
                    userid = 1,
                    id = 0,
                    title = "Nou post",
                    body = "Això és el body del meu nou post."
                )

                getPosts { result ->
                    posts = result
                }

                val removePostId = 1

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        posts = posts,
                        addPost = {
                            addNewPost(nouPost) { success ->
                                if (success) {
                                    Toast.makeText(
                                        this,
                                        "Post creat correctament!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    Toast.makeText(
                                        this,
                                        "Error en crear el post",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        },
                        removePost = {
                            deletePost(postId = removePostId) { success ->
                                if (success) {
                                    Toast.makeText(
                                        this,
                                        "Post eliminat correctament!",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    Toast.makeText(
                                        this,
                                        "Error en eliminar el post",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        }
                    )
                }
            }
        }
    }

    private fun getLeagues(onResult: (LeagueList) -> Unit) {
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_FOOTBALL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(LeagueService::class.java)
        //Corrutina
        lifecycleScope.launch {
            val leagues = service.getAllLeagues()
            onResult(leagues)
        }
    }

    private fun getPosts(onResult: (List<Post>) -> Unit) {
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_NEWAPI)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(NewApiService::class.java)
        //Corrutina
        lifecycleScope.launch {
            val posts = service.getAllPosts()
            onResult(posts)
        }
    }

    private fun addNewPost(nouPost: Post, onResult: (Boolean) -> Unit) {
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_NEWAPI)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(NewApiService::class.java)

        lifecycleScope.launch {
            try {
                val response = service.addNewPost(nouPost)

                if (response.isSuccessful) {
                    onResult(true)
                } else {
                    onResult(false)
                }
            } catch (_: Exception) {
                onResult(false)
            }
        }
    }

    private fun deletePost(postId: Int, onResult: (Boolean) -> Unit) {
        val retrofit = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_NEWAPI)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(NewApiService::class.java)

        lifecycleScope.launch {
            try {
                val response = service.deletePost(postId)

                if (response.isSuccessful) {
                    onResult(true)
                } else {
                    onResult(false)
                }
            } catch (_: Exception) {
                onResult(false)
            }
        }
    }
}

