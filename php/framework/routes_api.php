<?php
use Illuminate\Support\Facades\Route;
Route::get('/todos', fn () => [['id' => 1, 'title' => 'Learn Laravel']]);
