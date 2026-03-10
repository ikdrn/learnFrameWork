<?php
$path = parse_url($_SERVER['REQUEST_URI'], PHP_URL_PATH);
header('Content-Type: application/json');
if ($path === '/todos') {
  echo json_encode([["id"=>1,"title"=>"Learn vanilla PHP"]]);
} else {
  http_response_code(404); echo json_encode(["error"=>"not found"]);
}
