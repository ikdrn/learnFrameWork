use actix_web::{get, App, HttpResponse, HttpServer, Responder};
#[get("/todos")]
async fn todos() -> impl Responder {
    HttpResponse::Ok()
        .content_type("application/json")
        .body(r#"[{"id":1,"title":"Learn Actix"}]"#)
}
#[actix_web::main]
async fn main() -> std::io::Result<()> {
    HttpServer::new(|| App::new().service(todos))
        .bind(("0.0.0.0", 8000))?
        .run()
        .await
}
