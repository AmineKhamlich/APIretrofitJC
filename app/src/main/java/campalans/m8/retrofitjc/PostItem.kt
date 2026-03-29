package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun PostItemView(post: Post) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = post.title, style = Typography.headlineSmall)
        Text(text = post.body, style = Typography.bodyMedium)
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
    }
}
