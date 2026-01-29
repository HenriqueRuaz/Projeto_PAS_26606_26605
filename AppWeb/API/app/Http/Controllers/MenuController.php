<?php

namespace App\Http\Controllers;

use App\Models\Menu;
use App\Http\Requests\StoreMenuRequest;
use App\Http\Requests\UpdateMenuRequest;

class MenuController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
    $menus = Menu::paginate(6); // ou ->all()
    return view('menus.index', compact('menus'));
    }


    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        return view('menus.create');
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreMenuRequest $request)
    {
        Menu::create($request->validated());

        return redirect()->route('menus.index')
                ->withSuccess('Novo produto foi adicionado com sucesso.');
    }

    /**
     * Display the specified resource.
     */
    public function show(Menu $menus)
    {
        return view('menus.show', compact('menus'));
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Menu $menus)
    {
        return view('menus.edit', compact('menus'));
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(UpdateMenuRequest $request, Menu $menus)
    {
        $menus->update($request->validated());

        return redirect()->route('menus.index')
                ->withSuccess('Produto foi atualizado com sucesso.');
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Menu $menus)
    {
        $menus->delete();

        return redirect()->route('menus.index')
                ->withSuccess('Produto foi apagado com sucesso.');
    }
}
