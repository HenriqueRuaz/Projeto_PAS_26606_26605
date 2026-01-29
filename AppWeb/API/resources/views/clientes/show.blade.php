@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Detalhes do Cliente
                </div>
                <div class="float-end">
                    <a href="{{ route('produtos.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>
            <div class="card-body">

                    <div class="row">
                        <label for="id" class="col-md-4 col-form-label text-md-end text-start"><strong>id:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $cliente->id }}
                        </div>
                    </div>

                    <div class="row">
                        <label for="endereco" class="col-md-4 col-form-label text-md-end text-start"><strong>Endereco:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $cliente->endereco }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="username" class="col-md-4 col-form-label text-md-end text-start"><strong>username:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $cliente->username }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="senha" class="col-md-4 col-form-label text-md-end text-start"><strong>senha:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $cliente->senha }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="codigo" class="col-md-4 col-form-label text-md-end text-start"><strong>codigo:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $cliente->codigo }}
                        </div>
                    </div>
            </div>
        </div>
    </div>    
</div>