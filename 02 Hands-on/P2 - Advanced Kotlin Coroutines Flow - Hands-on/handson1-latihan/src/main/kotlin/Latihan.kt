import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()
    val profile = async { fetchUserProfile("1") }
    val posts = async { fetchUserPosts("1") }

    println(profile.await())
    println(posts.await())

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
