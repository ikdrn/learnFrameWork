import 'dart:convert';
import 'dart:io';
void main() async {
  final server = await HttpServer.bind('0.0.0.0', 8000);
  await for (final req in server) {
    if (req.uri.path == '/todos') {
      req.response.headers.contentType = ContentType.json;
      req.response.write(jsonEncode([{'id': 1, 'title': 'Learn vanilla Dart'}]));
    } else { req.response.statusCode = 404; }
    await req.response.close();
  }
}
