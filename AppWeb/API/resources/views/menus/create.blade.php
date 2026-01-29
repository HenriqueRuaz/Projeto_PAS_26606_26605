@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Add New Menu
                </div>
                <div class="float-end">
                    <a href="{{ route('menus.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>

            <div class="card-body">
                <form action="{{ route('menus.store') }}" method="post">
                    @csrf

                    <div class="mb-3 row">
                        <label for="nome" class="col-md-4 col-form-label text-md-end text-start">Nome</label>
                        <div class="col-md-6">
                            <input type="text" 
                                   class="form-control @error('nome') is-invalid @enderror" 
                                   id="nome" 
                                   name="nome" 
                                   value="{{ old('nome') }}">
                            @error('nome')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="preco" class="col-md-4 col-form-label text-md-end text-start">Preço</label>
                        <div class="col-md-6">
                            <input type="number" 
                                   step="0.01"
                                   class="form-control @error('preco') is-invalid @enderror" 
                                   id="preco" 
                                   name="preco" 
                                   value="{{ old('preco') }}">
                            @error('preco')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Detalhes</label>
                        <div class="col-md-6">
                            <input type="text" 
                                   name="detalhes" 
                                   class="form-control @error('detalhes') is-invalid @enderror" 
                                   value="{{ old('detalhes') }}">
                            @error('detalhes')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <input type="submit" 
                               class="col-md-3 offset-md-5 btn btn-primary" 
                               value="Add Menu">
                    </div>

                </form>
            </div>
        </div>
    </div>    
</div>

@endsection