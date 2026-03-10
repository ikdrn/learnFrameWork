require 'sinatra'
get('/todos') { content_type :json; '[{"id":1,"title":"Learn Sinatra"}]' }
