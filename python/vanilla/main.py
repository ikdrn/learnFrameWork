from http.server import BaseHTTPRequestHandler, HTTPServer
import json

todos=[{"id":1,"title":"Learn vanilla"}]

class Handler(BaseHTTPRequestHandler):
    def _send(self,data,status=200):
        body=json.dumps(data).encode()
        self.send_response(status)
        self.send_header("Content-Type","application/json")
        self.send_header("Content-Length",str(len(body)))
        self.end_headers(); self.wfile.write(body)
    def do_GET(self):
        if self.path=="/todos": self._send(todos)
        else: self._send({"error":"not found"},404)
    def do_POST(self):
        if self.path!="/todos": return self._send({"error":"not found"},404)
        length=int(self.headers.get("Content-Length",0))
        data=json.loads(self.rfile.read(length) or b"{}")
        item={"id":len(todos)+1,"title":data.get("title","untitled")}
        todos.append(item); self._send(item,201)

HTTPServer(("0.0.0.0",8000),Handler).serve_forever()
