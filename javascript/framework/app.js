const express = require('express');
const app = express();
app.use(express.json());
const todos = [{ id: 1, title: 'Learn Express' }];
app.get('/todos', (_, res) => res.json(todos));
app.post('/todos', (req, res) => {
  const item = { id: todos.length + 1, title: req.body?.title || 'untitled' };
  todos.push(item); res.status(201).json(item);
});
app.listen(8000);
