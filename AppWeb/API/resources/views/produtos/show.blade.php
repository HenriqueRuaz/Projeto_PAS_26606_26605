@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Product Information
                </div>
                <div class="float-end">
                    <a href="{{ route('produtos.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>
            <div class="card-body">

                    <div class="row">
                        <label for="id" class="col-md-4 col-form-label text-md-end text-start"><strong>id:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $produto->id }}
                        </div>
                    </div>

                    <div class="row">
                        <label for="nome" class="col-md-4 col-form-label text-md-end text-start"><strong>Nome:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $produto->nome }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="preco" class="col-md-4 col-form-label text-md-end text-start"><strong>preco:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $produto->preco }}
                        </div>
                    </div>
            </div>
        </div>
    </div>    
</div>