var app = WebApplication.CreateBuilder(args).Build();
app.MapGet("/todos", () => new[] { new { id = 1, title = "Learn ASP.NET Core" } });
app.Run("http://0.0.0.0:8000");
