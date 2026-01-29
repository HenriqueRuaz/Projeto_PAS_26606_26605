@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">Editar Item</div>
                <div class="float-end">
                    <a href="{{ route('itensencomendas.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>

            <div class="card-body">
                <form action="{{ route('itensencomendas.update', $itensencomenda->id) }}" method="post">
                    @csrf
                    @method('PUT')

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">ID</label>
                        <div class="col-md-6">
                            <input type="number" class="form-control" value="{{ $itensencomenda->id }}" readonly>
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Encomenda ID</label>
                        <div class="col-md-6">
                            <input type="number" name="encomenda_id" class="form-control" value="{{ $itensencomenda->encomenda_id }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Produto ID</label>
                        <div class="col-md-6">
                            <input type="number" name="produto_id" class="form-control" value="{{ $itensencomenda->produto_id }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Quantidade</label>
                        <div class="col-md-6">
                            <input type="number" name="quantidade" class="form-control" value="{{ $itensencomenda->quantidade }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <input type="submit" class="col-md-3 offset-md-5 btn btn-primary" value="Atualizar">
                    </div>

                </form>
            </div>
        </div>
    </div>
</div>

@endsection