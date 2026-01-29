<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\Api\ProdutosController;
use App\Http\Controllers\Api\MenuController;
use App\Http\Controllers\Api\EncomendasController;
use App\Http\Controllers\Api\ItensencomendasController;
use App\Http\Controllers\Api\ClienteController;


Route::apiResource('produtos', ProdutosController::class);
Route::apiResource('menus', MenuController::class);
Route::apiResource('encomendas', EncomendasController::class);
Route::apiResource('itensencomendas', ItensencomendasController::class);
Route::apiResource('clientes', ClienteController::class);

Route::post('login', [ClienteController::class, 'login']);
Route::post('register', [ClienteController::class, 'register']);
Route::post('recover', [ClienteController::class, 'recover']);

Route::get('clientes/{id}/encomendas', [EncomendasController::class, 'porCliente']);
Route::get('/encomendas/cliente/{id}/com-itens', [EncomendasController::class, 'porClienteComItens']);
Route::put('/encomendas/{id}/definir-tempo', [EncomendasController::class, 'definirTempo']);
