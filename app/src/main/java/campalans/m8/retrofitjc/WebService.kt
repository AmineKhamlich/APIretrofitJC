package campalans.m8.retrofitjc


import retrofit2.Response
import retrofit2.http.*
interface WebService {
    // 1. Llistar tots els elements
    @GET(Constants.POSTS_PATH)
    suspend fun getAllPosts(): Response<List<Post>>
    // 2. Llistar només un element
    @GET("${Constants.POSTS_PATH}/{id}")
    suspend fun getPostById(@Path("id") id: Int): Response<Post>
    // 3. Crear un element
    @POST(Constants.POSTS_PATH)
    suspend fun createPost(@Body post: Post): Response<Post>
    // 4. Eliminar algun element
    @DELETE("${Constants.POSTS_PATH}/{id}")
    suspend fun deletePost(@Path("id") id: Int): Response<Unit>
}