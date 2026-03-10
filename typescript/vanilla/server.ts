import { createServer } from 'http';
let todos = [{ id: 1, title: 'Learn vanilla TS' }];
createServer((req, res) => {
  if (req.method === 'GET' && req.url === '/todos') {
    res.setHeader('Content-Type', 'application/json');
    return res.end(JSON.stringify(todos));
  }
  res.statusCode = 404; res.end('Not Found');
}).listen(8000);
