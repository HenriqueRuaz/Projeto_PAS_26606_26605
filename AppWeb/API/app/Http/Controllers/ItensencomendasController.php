<?php

namespace App\Http\Controllers;

use App\Models\Itensencomendas;
use App\Http\Requests\StoreItensencomendaRequest;
use App\Http\Requests\UpdateItensencomendaRequest;

class ItensencomendasController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
         return view('itensencomendas.index', [
            'itensencomendas' => Itensencomendas::latest()->paginate(6)
        ]);
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        return view('itensencomendas.create');
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreItensencomendaRequest $request)
    {
        Itensencomendas::create($request->validated());

        return redirect()->route('Itensencomendas.index')
                ->withSuccess('Novo item foi adicionado com sucesso.');
    }

    /**
     * Display the specified resource.
     */
    public function show(Itensencomendas $itensencomenda)
    {
        return view('itensencomendas.show', compact('itensencomendas'));
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Itensencomendas $itensencomenda)
    {
        return view('itensencomendas.edit', compact('itensencomendas'));
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateItensencomendaRequest $request, Itensencomendas $itensencomendas)
    {
        $itensencomendas->update($request->validated());

        return redirect()->route('Itensencomendas.index')
                ->withSuccess('Item foi atualizado com sucesso.');
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Itensencomendas $itensencomendas)
    {
        $itensencomendas->delete();

        return redirect()->route('Itensencomendas.index')
                ->withSuccess('Item foi apagado com sucesso.');
    }
}
