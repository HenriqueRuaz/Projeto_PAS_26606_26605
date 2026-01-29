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
            <div class="card-header">Lista de Clientes </div>
            <div class="card-body">
                <a href="{{ route('clientes.create') }}" class="btn btn-success btn-sm my-2">
                    <i class="bi bi-plus-circle"></i> Adicionar novo cliente
                </a>

                <table class="table table-striped table-bordered">
                    <thead>
                      <tr>
                        <th scope="col">S#</th>
                        <th scope="col">Id</th>
                        <th scope="col">Endereço</th>
                        <th scope="col">Username</th>
                        <th scope="col">Senha</th>
                        <th scope="col">Código</th>
                        <th scope="col">Action</th>
                      </tr>
                    </thead>
                    <tbody>
                      @forelse ($clientes as $cliente)
                    <tr>
                        <td>{{ $loop->iteration }}</td>          
                        <td>{{ $cliente->id }}</td>             
                        <td>{{ $cliente->endereco }}</td>       
                        <td>{{ $cliente->username }}</td>       
                        <td>{{ $cliente->senha }}</td>          
                        <td>{{ $cliente->codigo }}</td> 
                    <td>
                        <form action="{{ route('clientes.destroy', $cliente->id) }}" method="post">
                                    @csrf
                                    @method('DELETE')

                                    <a href="{{ route('clientes.show', $cliente->id) }}" class="btn btn-warning btn-sm">
                                        <i class="bi bi-eye"></i> Show
                                    </a>

                                    <a href="{{ route('clientes.edit', $cliente->id) }}" class="btn btn-primary btn-sm">
                                        <i class="bi bi-pencil-square"></i> Edit
                                    </a>

                                    <button type="submit" class="btn btn-danger btn-sm"
                                        onclick="return confirm('Tem certeza que deseja apagar este cliente?');">
                                        <i class="bi bi-trash"></i> Delete
                                    </button>
                                </form>
                            </td>
                    </tr>
                        @empty
                            <tr>
                                <td colspan="7" class="text-center">
                                    <span class="text-danger"><strong>Nenhum cliente encontrado</strong></span>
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

