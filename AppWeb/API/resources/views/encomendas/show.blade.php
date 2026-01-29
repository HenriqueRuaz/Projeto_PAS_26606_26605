@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Detalhes da Encomenda
                </div>
                <div class="float-end">
                    <a href="{{ route('encomendas.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>
            <div class="card-body">

                    <div class="row">
                        <label for="id" class="col-md-4 col-form-label text-md-end text-start"><strong>id:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $encomenda->id }}
                        </div>
                    </div>

                    <div class="row">
                        <label for="id_cliente" class="col-md-4 col-form-label text-md-end text-start"><strong>id_cliente:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $encomenda->id_cliente }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="total" class="col-md-4 col-form-label text-md-end text-start"><strong>total:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $encomenda->total }}
                        </div>
                    </div>
                    <div class="row">
                        <label for="tempo_estimado" class="col-md-4 col-form-label text-md-end text-start"><strong>tempo_estimado:</strong></label>
                        <div class="col-md-6" style="line-height: 35px;">
                            {{ $encomenda->tempo_estimado }}
                        </div>
                    </div>
            </div>
        </div>
    </div>    
</div>