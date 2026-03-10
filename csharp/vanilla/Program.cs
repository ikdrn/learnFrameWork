using System.Net;
var listener = new HttpListener();
listener.Prefixes.Add("http://localhost:8000/"); listener.Start();
while (true) {
  var ctx = await listener.GetContextAsync();
  if (ctx.Request.Url?.AbsolutePath == "/todos") {
    var bytes = System.Text.Encoding.UTF8.GetBytes("[{"id":1,"title":"Learn vanilla C#"}]");
    ctx.Response.ContentType = "application/json"; ctx.Response.OutputStream.Write(bytes); }
  else { ctx.Response.StatusCode = 404; }
  ctx.Response.Close();
}
