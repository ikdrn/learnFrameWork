import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
fun main() { embeddedServer(Netty, port=8000){ routing { get("/todos") { call.respond(listOf(mapOf("id" to 1,"title" to "Learn Ktor"))) } } }.start(wait=true) }
