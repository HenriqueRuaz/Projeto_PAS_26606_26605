@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Edit Menu
                </div>
                <div class="float-end">
                    <a href="{{ route('menus.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>

            <div class="card-body">
                <form action="{{ route('menus.update', $menu->id) }}" method="post">
                    @csrf
                    @method("PUT")

                    <div class="mb-3 row">
                        <label for="id" class="col-md-4 col-form-label text-md-end text-start">ID</label>
                        <div class="col-md-6">
                            <input type="number" 
                                   class="form-control" 
                                   id="id" 
                                   name="id" 
                                   value="{{ $menu->id }}" 
                                   readonly>
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="nome" class="col-md-4 col-form-label text-md-end text-start">Nome</label>
                        <div class="col-md-6">
                            <input type="text" 
                                   class="form-control @error('nome') is-invalid @enderror" 
                                   id="nome" 
                                   name="nome" 
                                   value="{{ old('nome', $menu->nome) }}">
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
                                   value="{{ old('preco', $menu->preco) }}">
                            @error('preco')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="detalhes" class="col-md-4 col-form-label text-md-end text-start">Detalhes</label>
                        <div class="col-md-6">
                            <input type="text" 
                                   id="detalhes"
                                   name="detalhes" 
                                   class="form-control @error('detalhes') is-invalid @enderror" 
                                   value="{{ old('detalhes', $menu->detalhes) }}">
                            @error('detalhes')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <input type="submit" 
                               class="col-md-3 offset-md-5 btn btn-primary" 
                               value="Update Menu">
                    </div>

                </form>
            </div>
        </div>
    </div>    
</div>

@endsection