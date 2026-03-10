const http = require('http');
const todos = [{ id: 1, title: 'Learn vanilla' }];

http.createServer((req, res) => {
  if (req.method === 'GET' && req.url === '/todos') {
    res.writeHead(200, { 'Content-Type': 'application/json' });
    return res.end(JSON.stringify(todos));
  }
  if (req.method === 'POST' && req.url === '/todos') {
    let body = '';
    req.on('data', c => body += c);
    req.on('end', () => {
      const data = body ? JSON.parse(body) : {};
      const item = { id: todos.length + 1, title: data.title || 'untitled' };
      todos.push(item);
      res.writeHead(201, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify(item));
    });
    return;
  }
  res.writeHead(404); res.end('Not Found');
}).listen(8000);
