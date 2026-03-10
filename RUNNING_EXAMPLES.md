# RUNNING_EXAMPLES

> 同じ題材: `GET /todos` と `POST /todos` を持つ最小API

## Python
- vanilla: `python python/vanilla/main.py`
- framework(Flask): `pip install -r python/framework/requirements.txt && python python/framework/app.py`

## JavaScript
- vanilla: `node javascript/vanilla/server.js`
- framework(Express): `cd javascript/framework && npm install && npm start`

## TypeScript
- vanilla: `cd typescript/vanilla && npm install && npm run build && node dist/server.js`
- framework(Express+TS): `cd typescript/framework && npm install && npm run dev`

## Java
- vanilla: `javac java/vanilla/Main.java && java -cp java/vanilla Main`
- framework(Spring Boot): `cd java/framework && mvn spring-boot:run`

## PHP
- vanilla: `php -S localhost:8080 -t php/vanilla`
- framework(Laravel style): `cd php/framework && composer install`（Laravel本体に `routes/api.php` を貼り付け）

## Ruby
- vanilla: `ruby ruby/vanilla/server.rb`
- framework(Sinatra): `bundle install && ruby ruby/framework/app.rb`

## C#
- vanilla: `dotnet run --project csharp/vanilla`
- framework(ASP.NET Core): `dotnet run --project csharp/framework`

## Go
- vanilla: `go run go/vanilla/main.go`
- framework(Gin): `cd go/framework && go run .`

## Swift
- vanilla: `swift swift/vanilla/main.swift`
- framework(Vapor): `cd swift/framework && swift run`

## Kotlin
- vanilla: `kotlinc kotlin/vanilla/Main.kt -include-runtime -d kotlin/vanilla/app.jar && java -jar kotlin/vanilla/app.jar`
- framework(Ktor): `cd kotlin/framework && ./gradlew run`

## Rust
- vanilla: `rustc rust/vanilla/main.rs -o rust/vanilla/app && ./rust/vanilla/app`
- framework(Actix-web): `cd rust/framework && cargo run`

## Dart
- vanilla: `dart run dart/vanilla/main.dart`
- framework(shelf): `dart pub get --directory dart/framework && dart run dart/framework/main.dart`
