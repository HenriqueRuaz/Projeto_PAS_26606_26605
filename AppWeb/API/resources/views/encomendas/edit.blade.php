@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        @session('success')
            <div class="alert alert-success" role="alert">
                {{ $value }}
            </div>
        @endsession

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Editar Encomenda
                </div>
                <div class="float-end">
                    <a href="{{ route('encomendas.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>
            <div class="card-body">
                <form action="{{ route('encomendas.update', $encomenda->id) }}" method="post">
                    @csrf
                    @method("PUT")

                    <div class="mb-3 row">
                        <label for="id" class="col-md-4 col-form-label text-md-end text-start">id</label>
                        <div class="col-md-6">
                          <input type="number" class="form-control @error('id') is-invalid @enderror" id="id" name="id" value="{{ $encomenda->id }}" readonly>
                            @error('id')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>

                    <div class="mb-3 row">
                        <label for="id_cliente" class="col-md-4 col-form-label text-md-end text-start">id_cliente</label>
                        <div class="col-md-6">
                          <input type="number" class="form-control @error('id_cliente') is-invalid @enderror" id="id_cliente" name="id_cliente" value="{{ $encomenda->id_cliente }}">
                            @error('id_cliente')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="total" class="col-md-4 col-form-label text-md-end text-start">total</label>
                        <div class="col-md-6">
                          <input type="number" step="0.01" class="form-control @error('total') is-invalid @enderror" id="total" name="total" value="{{ $encomenda->total }}">
                            @error('total')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="tempo_estimado" class="col-md-4 col-form-label text-md-end text-start">tempo_estimado</label>
                        <div class="col-md-6">
                          <input type="integer" step="0.01" class="form-control @error('tempo_estimmado') is-invalid @enderror" id="tempo_estimado" name="tempo_estimado" value="{{ $encomenda->tempo_estimado }}">
                            @error('tempo_estimado')
                                <span class="text-danger">{{ $message }}</span>
                            @enderror
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <input type="submit" class="col-md-3 offset-md-5 btn btn-primary" value="Update">
                    </div>
                    
                </form>
            </div>
        </div>
    </div>    
</div>
    
@endsection