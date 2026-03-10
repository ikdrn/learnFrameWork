import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
fun main(){
 val s=HttpServer.create(InetSocketAddress(8000),0)
 s.createContext("/todos") { ex ->
  val body="""[{"id":1,"title":"Learn vanilla Kotlin"}]"""
  ex.responseHeaders.add("Content-Type","application/json")
  ex.sendResponseHeaders(200, body.toByteArray().size.toLong())
  ex.responseBody.use { it.write(body.toByteArray()) }
 }
 s.start()
}
