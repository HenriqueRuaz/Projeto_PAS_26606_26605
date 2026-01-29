<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Http\Requests\StoreItensencomendasRequest;
use App\Http\Requests\UpdateItensencomendasRequest;
use App\Http\Resources\ItensEncomendasResource;
use App\Models\Itensencomendas;
use Illuminate\Http\Request;

class ItensencomendasController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $itensencomendas = Itensencomendas::all();
        return ItensEncomendasResource::collection($itensencomendas);
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreItensencomendasRequest $request)
    {
        $itensencomendas = Itensencomendas::create($request->validated());
        return new ItensEncomendasResource($itensencomendas);
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $itensencomenda = Itensencomendas::findOrFail($id);
        return new ItensEncomendasResource($itensencomenda);
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateItensencomendasRequest $request, Itensencomendas $itensencomenda)
    {
        $itensencomenda->update($request->validated());
        return new ItensEncomendasResource($itensencomenda);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Itensencomendas $itensencomenda)
    {
        $itensencomenda->delete();
        return new ItensEncomendasResource($itensencomenda);
    }
}