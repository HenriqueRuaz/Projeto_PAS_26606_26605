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
            <div class="card-header">Itens da Encomenda</div>
            <div class="card-body">

                <a href="{{ route('itensencomendas.create') }}" class="btn btn-success btn-sm my-2">
                    <i class="bi bi-plus-circle"></i> Adicionar item
                </a>

                <table class="table table-striped table-bordered">
                    <thead>
                      <tr>
                        <th>S#</th>
                        <th>ID</th>
                        <th>Encomenda</th>
                        <th>Produto</th>
                        <th>Quantidade</th>
                        <th>Ações</th>
                      </tr>
                    </thead>
                    <tbody>
                        @forelse ($itensencomendas as $item)
                        <tr>
                            <th>{{ $loop->iteration }}</th>
                            <td>{{ $item->id }}</td>
                            <td>{{ $item->encomenda_id }}</td>
                            <td>{{ $item->produto_id }}</td>
                            <td>{{ $item->quantidade }}</td>
                            <td>
                                <form action="{{ route('itensencomendas.destroy', $item->id) }}" method="post">
                                    @csrf
                                    @method('DELETE')

                                    <a href="{{ route('itensencomendas.show', $item->id) }}" class="btn btn-warning btn-sm">
                                        <i class="bi bi-eye"></i> Show
                                    </a>

                                    <a href="{{ route('itensencomendas.edit', $item->id) }}" class="btn btn-primary btn-sm">
                                        <i class="bi bi-pencil-square"></i> Edit
                                    </a>

                                    <button type="submit" class="btn btn-danger btn-sm"
                                        onclick="return confirm('Deseja apagar este item?');">
                                        <i class="bi bi-trash"></i> Delete
                                    </button>
                                </form>
                            </td>
                        </tr>
                        @empty
                            <td colspan="6" class="text-center text-danger">
                                <strong>Nenhum item encontrado</strong>
                            </td>
                        @endforelse
                    </tbody>
                </table>

                {{ $itensencomendas->links() }}

            </div>
        </div>
    </div>
</div>

@endsection