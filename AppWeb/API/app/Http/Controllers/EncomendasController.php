<?php

namespace App\Http\Controllers;

use App\Models\Encomenda;
use App\Http\Requests\StoreEncomendasRequest;
use App\Http\Requests\UpdateEncomendasRequest;

class EncomendasController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
         return view('encomendas.index', [
            'encomendas' => Encomenda::latest()->paginate(3)
        ]);
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
         return view('encomendas.create');
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreEncomendasRequest $request)
    {
        Encomenda::create($request->validated());

        return redirect()->route('encomendas.index')
                ->withSuccess('Nova Encomenda foi adicionada com sucesso.');
    }

    /**
     * Display the specified resource.
     */
    public function show(Encomenda $encomenda)
    {
        return view('encomendas.show', compact('encomenda'));
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Encomenda $encomenda)
    {
        return view('encomendas.edit', compact('encomenda'));
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateEncomendasRequest $request, Encomenda $encomenda)
    {
        $encomenda->update($request->validated());

        return redirect()->route('encomendas.index')
                ->withSuccess('Encomenda foi atualizada com sucesso.');
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Encomenda $encomenda)
    {
        $encomenda->delete();

        return redirect()->route('encomendas.index')
                ->withSuccess('Encomenda foi apagada com sucesso.');
    }
    
}
