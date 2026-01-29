<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Http\Requests\StoreProdutosRequest;
use App\Http\Requests\UpdateProdutosRequest;
use App\Models\Produto;
use Illuminate\Http\Request;
use App\Http\Resources\ProdutosResource;


class ProdutosController extends Controller
{
    /**
     * Display a listing of the resource.
     */
public function index()
{
    return Produto::all();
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
    public function store(StoreProdutosRequest $request)
    {
        $produto = Produto::create($request->validated());
        return new ProdutosResource($produto);
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $produto = Produto::findOrFail($id);
        return new ProdutosResource($produto);
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Produto $produto)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateProdutosRequest $request, Produto $produto)
    {
        $produto->update($request->validated());
        return new ProdutosResource($produto);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Produto $produto)
    {
       $produto->delete();
        return new ProdutosResource($produto);

        //return response(null, 204);
        // return new ProdutosResource(null);
    }
}
