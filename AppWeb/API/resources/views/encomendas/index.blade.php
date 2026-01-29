@extends('layouts.app')

@section('content')

<div class="row justify-content-center mt-3">
    <div class="col-md-12">

        @session('success')
            <div class="alert alert-success" role="alert">
                {{ $value }}
            </div>
        @endsession

        <div class="card">
            <div class="card-header">Lista de Encomendas </div>
            <div class="card-body">
                <a href="{{ route('encomendas.create') }}" class="btn btn-success btn-sm my-2">
                    <i class="bi bi-plus-circle"></i> Adicionar nova encomenda
                </a>

                <table class="table table-striped table-bordered">
                    <thead>
                      <tr>
                        <th scope="col">S#</th>
                        <th scope="col">Id</th>
                        <th scope="col">Id_cliente</th>
                        <th scope="col">total</th>
                        <th scope="col">tempo_estimado</th>
                        <th scope="col">Action</th>
                      </tr>
                    </thead>
                    <tbody>
                      @forelse ($encomendas as $encomenda)
                    <tr>
                        <td>{{ $loop->iteration }}</td>          
                        <td>{{ $encomenda->id }}</td>             
                        <td>{{ $encomenda->id_cliente }}</td>       
                        <td>{{ $encomenda->total }}</td>       
                        <td>{{ $encomenda->tempo_estimado }}</td>          
                    <td>
                        <form action="{{ route('encomendas.destroy', $encomenda->id) }}" method="post">
                                    @csrf
                                    @method('DELETE')

                                    <a href="{{ route('encomendas.show', $encomenda->id) }}" class="btn btn-warning btn-sm">
                                        <i class="bi bi-eye"></i> Show
                                    </a>

                                    <a href="{{ route('encomendas.edit', $encomenda->id) }}" class="btn btn-primary btn-sm">
                                        <i class="bi bi-pencil-square"></i> Edit
                                    </a>

                                    <button type="submit" class="btn btn-danger btn-sm"
                                        onclick="return confirm('Tem certeza que deseja apagar esta Encomenda?');">
                                        <i class="bi bi-trash"></i> Delete
                                    </button>
                                </form>
                            </td>
                    </tr>
                        @empty
                            <tr>
                                <td colspan="7" class="text-center">
                                    <span class="text-danger"><strong>Nenhuma Encomenda encontrada</strong></span>
                                </td>
                            </tr>
                        @endforelse
                    </tbody>
                  </table>
            </div>
        </div>
    </div>    
</div>

@endsection

