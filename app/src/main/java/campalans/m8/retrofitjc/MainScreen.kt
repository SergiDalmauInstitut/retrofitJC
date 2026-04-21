package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.domain.model.newApi.Post
import campalans.m8.retrofitjc.ui.theme.Typography
import campalans.m8.retrofitjc.ui.theme.presentation.newApi.PostItemView

@Composable
fun MainView(
    modifier: Modifier = Modifier,
    posts: List<Post>,
    addPost: () -> Unit,
    removePost: () -> Unit
) {

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column {
            Text(
                text = "Posts",
                modifier = Modifier.fillMaxWidth(),
                style = Typography.displayMedium,
                textAlign = TextAlign.Center
            )

            LazyColumn {
                items(posts) {
                    PostItemView(it)
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Button(
                onClick = addPost,
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    text = "Afegir post",
                    style = Typography.bodyMedium
                )
            }
            Button(
                onClick = removePost,
                modifier = Modifier.padding(8.dp),
                colors = ButtonDefaults.buttonColors(lightColorScheme().error)
            ) {
                Text(
                    text = "Esborrar post",
                    style = Typography.bodyMedium
                )
            }

        }
    }
}