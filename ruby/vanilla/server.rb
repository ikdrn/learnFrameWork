require 'webrick'
server = WEBrick::HTTPServer.new Port: 8000
server.mount_proc '/todos' do |_, res|
  res['Content-Type'] = 'application/json'
  res.body = '[{"id":1,"title":"Learn vanilla Ruby"}]'
end
trap('INT') { server.shutdown }
server.start
