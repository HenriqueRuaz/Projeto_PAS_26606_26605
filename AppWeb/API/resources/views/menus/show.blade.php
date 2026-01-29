@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-8">

        <div class="card">
            <div class="card-header">
                <div class="float-start">
                    Menu Information
                </div>
                <div class="float-end">
                    <a href="{{ route('menus.index') }}" class="btn btn-primary btn-sm">&larr; Back</a>
                </div>
            </div>

            <div class="card-body">

                <div class="row">
                    <label class="col-md-4 col-form-label text-md-end text-start"><strong>ID:</strong></label>
                    <div class="col-md-6" style="line-height: 35px;">
                        {{ $menu->id }}
                    </div>
                </div>

                <div class="row">
                    <label class="col-md-4 col-form-label text-md-end text-start"><strong>Nome:</strong></label>
                    <div class="col-md-6" style="line-height: 35px;">
                        {{ $menu->nome }}
                    </div>
                </div>

                <div class="row">
                    <label class="col-md-4 col-form-label text-md-end text-start"><strong>Preço:</strong></label>
                    <div class="col-md-6" style="line-height: 35px;">
                        {{ $menu->preco }}
                    </div>
                </div>

                <div class="row">
                    <label class="col-md-4 col-form-label text-md-end text-start"><strong>Detalhes:</strong></label>
                    <div class="col-md-6" style="line-height: 35px;">
                        {{ $menu->detalhes }}
                    </div>
                </div>

            </div>
        </div>
    </div>    
</div>

@endsection