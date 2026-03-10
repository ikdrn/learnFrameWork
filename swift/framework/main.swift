import Vapor
let app = Application(.development)
app.get("todos") { _ in [["id":1,"title":"Learn Vapor"]] }
try app.run()
