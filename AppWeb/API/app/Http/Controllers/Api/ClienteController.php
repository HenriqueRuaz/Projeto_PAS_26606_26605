<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Http\Requests\StoreClienteRequest;
use App\Http\Requests\UpdateClienteRequest;
use App\Http\Resources\ClientesResource;
use App\Models\Cliente;
use Illuminate\Http\Request;

class ClienteController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $cliente = Cliente::all();
        return ClientesResource::collection($cliente);
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        //
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreClienteRequest $request)
    {
        $cliente = Cliente::create($request->validated());
        return new ClientesResource($cliente);
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $cliente = Cliente::findOrFail($id);
        return new ClientesResource($cliente);
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Cliente $cliente)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateClienteRequest $request, Cliente $cliente)
    {
        $cliente->update($request->validated());
        return new ClientesResource($cliente);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Cliente $cliente)
    {
        $cliente->delete();
        return new ClientesResource($cliente);

        //return response(null, 204);
        // return new ClientesResource(null);
    }

    public function login(Request $request)
{
    $cliente = Cliente::where('username', $request->username)
                      ->where('senha', $request->senha)
                      ->first();

    if (!$cliente) {
        return response()->json(['error' => 'Credenciais inválidas'], 401);
    }

    return response()->json($cliente);
}

    public function register(Request $request)
    {
        $cliente = Cliente::create($request->all());
        return new ClientesResource($cliente);
    }

    public function recover(Request $request)
{
    try {
        $cliente = Cliente::where('username', $request->username)
                          ->where('codigo', $request->codigo)
                          ->first();

        if (!$cliente) {
            return response()->json(['error' => 'Código ou username inválido'], 404);
        }

        $cliente->senha = $request->senha;
        $cliente->save();

        return response()->json(['success' => true], 200);

    } catch (\Exception $e) {
        return response()->json([
            'error' => 'Erro interno',
            'message' => $e->getMessage()
        ], 500);
    }
}
}
