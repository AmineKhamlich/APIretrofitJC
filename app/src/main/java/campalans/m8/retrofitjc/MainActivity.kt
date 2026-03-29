package campalans.m8.retrofitjc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicialitzem el servei
        val service = Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WebService::class.java)

        setContent {
            RetrofitJCTheme {
                var posts by remember { mutableStateOf<List<Post>>(emptyList()) }
                var statusMessage by remember { mutableStateOf("Fes clic a un botó") }

                // 1. LLISTAR TOTS (en obrir l'app)
                LaunchedEffect(Unit) {
                    val response = service.getAllPosts()
                    if (response.isSuccessful) posts = response.body() ?: emptyList()
                }

                Column {
                    Text(text = statusMessage, modifier = Modifier.padding(16.dp))

                    Row {
                        // 2. LLISTAR UN ELEMENT (el post 1)
                        Button(onClick = {
                            lifecycleScope.launch {
                                val res = service.getPostById(1)
                                statusMessage = "Post 1 rebut: " + res.body()?.title
                            }
                        }) { Text("Post 1") }

                        // 3. CREAR UN ELEMENT
                        Button(onClick = {
                            lifecycleScope.launch {
                                val nouPost = Post(1, 0, "Títol nou", "Body nou")
                                val res = service.createPost(nouPost)
                                statusMessage = "Creat! ID: " + res.body()?.id
                            }
                        }) { Text("Crear") }

                        // 4. ELIMINAR UN ELEMENT (el post 1)
                        Button(onClick = {
                            lifecycleScope.launch {
                                val res = service.deletePost(1)
                                if (res.isSuccessful) statusMessage = "Esborrat!"
                            }
                        }) { Text("Esborrar") }
                    }

                    // Aquest és el LLISTAR TOTS
                    MainView(posts = posts)
                }
            }
        }
    }
}
