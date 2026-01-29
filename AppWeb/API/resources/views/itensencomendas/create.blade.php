@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">Adicionar Item</div>
                <div class="float-end">
                    <a href="{{ route('itensencomendas.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>

            <div class="card-body">
                <form action="{{ route('itensencomendas.store') }}" method="post">
                    @csrf

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Encomenda ID</label>
                        <div class="col-md-6">
                            <input type="number" name="encomenda_id" class="form-control" value="{{ old('encomenda_id') }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Produto ID</label>
                        <div class="col-md-6">
                            <input type="number" name="produto_id" class="form-control" value="{{ old('produto_id') }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label class="col-md-4 col-form-label text-md-end text-start">Quantidade</label>
                        <div class="col-md-6">
                            <input type="number" name="quantidade" class="form-control" value="{{ old('quantidade') }}">
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <input type="submit" class="col-md-3 offset-md-5 btn btn-success" value="Adicionar">
                    </div>

                </form>
            </div>
        </div>
    </div>
</div>

@endsection