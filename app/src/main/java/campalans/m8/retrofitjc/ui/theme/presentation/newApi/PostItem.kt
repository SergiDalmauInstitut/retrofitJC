package campalans.m8.retrofitjc.ui.theme.presentation.newApi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.domain.model.newApi.Post
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun PostItemView(post: Post) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Image,
            contentDescription = null,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Column {
            Text(
                text = post.title,
                style = Typography.headlineMedium
            )
            Text(
                text = post.body,
                style = Typography.bodyMedium
            )
            HorizontalDivider()
        }
    }
}