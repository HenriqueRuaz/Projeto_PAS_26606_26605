<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\MenuController;
use App\Http\Controllers\EncomendasController;   
use App\Http\Controllers\ItensencomendasController;
use App\Http\Controllers\ClienteController;
use App\Http\Controllers\ProdutosController;

Route::get('/', function () {
    return view('welcome');
}); 

Route::resource('produtos', ProdutosController::class);
Route::resource('menus', MenuController::class);
Route::resource('encomendas', EncomendasController::class);
Route::resource('itensencomendas', ItensencomendasController::class);
Route::resource('clientes', ClienteController::class);