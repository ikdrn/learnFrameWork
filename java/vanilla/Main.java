import com.sun.net.httpserver.HttpServer;
import java.io.*;import java.net.*;
public class Main {
  public static void main(String[] args) throws Exception {
    HttpServer server=HttpServer.create(new InetSocketAddress(8000),0);
    server.createContext("/todos",ex->{
      String json="[{"id":1,"title":"Learn vanilla Java"}]";
      ex.getResponseHeaders().add("Content-Type","application/json");
      ex.sendResponseHeaders(200,json.getBytes().length);
      ex.getResponseBody().write(json.getBytes()); ex.close();
    });
    server.start();
  }
}
