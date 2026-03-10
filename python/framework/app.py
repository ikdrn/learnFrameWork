from flask import Flask, request, jsonify
app=Flask(__name__)
todos=[{"id":1,"title":"Learn Flask"}]

@app.get('/todos')
def get_todos():
    return jsonify(todos)

@app.post('/todos')
def create_todo():
    data=request.get_json(silent=True) or {}
    item={"id":len(todos)+1,"title":data.get("title","untitled")}
    todos.append(item)
    return jsonify(item),201

if __name__=='__main__':
    app.run(host='0.0.0.0',port=8000)
