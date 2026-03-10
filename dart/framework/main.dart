import 'dart:io';
import 'package:shelf/shelf.dart';
import 'package:shelf/shelf_io.dart' as io;
Response todos(Request _) => Response.ok('[{"id":1,"title":"Learn shelf"}]', headers: {'content-type':'application/json'});
void main() async { final handler = (Request r) => r.url.path == 'todos' ? todos(r) : Response.notFound('not found'); await io.serve(handler, InternetAddress.anyIPv4, 8000); }
