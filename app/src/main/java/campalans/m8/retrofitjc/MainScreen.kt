package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun MainView(modifier: Modifier = Modifier, posts: List<Post>) {

    Column(modifier){
        Text(
            text = "Posts de JSONPlaceholder",
            modifier = Modifier.fillMaxWidth(),
            style = Typography.displaySmall,
            textAlign = TextAlign.Center
        )

        LazyColumn {
            items(posts) { post ->
                PostItemView(post)
            }
        }
    }
}