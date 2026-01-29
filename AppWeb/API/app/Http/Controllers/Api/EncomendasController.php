<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Encomenda;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class EncomendasController extends Controller
{
    /**
     * Listar todas as encomendas
     */
    public function index()
    {
        return Encomenda::all();
    }

    /**
     * Criar nova encomenda
     */
    public function store(Request $request)
{
    try {
        // Criar encomenda base
        $encomenda = Encomenda::create([
            'id_cliente' => $request->id_cliente,
            'total' => 0,
        ]);

        $total = 0;

        // Inserir produtos
        foreach ($request->produtos ?? [] as $produto) {

            $preco = DB::table('produtos')
                ->where('id', $produto['id_produto'])
                ->value('preco') ?? 0;

            DB::table('itensencomendas')->insert([
                'id_encomenda' => $encomenda->id,
                'id_produto' => $produto['id_produto'], // produto real
                'id_menu' => 0,                         // dummy
                'quantidade' => $produto['quantidade'],
                'preco_unitario' => $preco
            ]);

            $total += $preco * $produto['quantidade'];
        }

        // Inserir menus
        foreach ($request->menus ?? [] as $menu) {

            $preco = DB::table('menus')
                ->where('id', $menu['id_menu'])
                ->value('preco') ?? 0;

            DB::table('itensencomendas')->insert([
                'id_encomenda' => $encomenda->id,
                'id_produto' => 0,                      // dummy
                'id_menu' => $menu['id_menu'],          // menu real
                'quantidade' => $menu['quantidade'],
                'preco_unitario' => $preco
            ]);

            $total += $preco * $menu['quantidade'];
        }

        // Atualizar total
        $encomenda->total = $total;
        $encomenda->save();

        return response()->json([
            'success' => true,
            'id' => $encomenda->id,
            'id_cliente' => $encomenda->id_cliente,
            'total' => $total,
            'tempo_estimado' => $encomenda->tempo_estimado
        ], 201);

    } catch (\Exception $e) {
        return response()->json([
            'error' => 'Erro ao criar encomenda',
            'message' => $e->getMessage()
        ], 500);
    }
}
    /**
     * Mostrar encomenda específica
     */
    public function show(string $id)
    {
        return Encomenda::findOrFail($id);
    }

    /**
     * Atualizar encomenda
     */
    public function update(Request $request, Encomenda $encomenda)
    {
        $encomenda->update($request->all());
        return $encomenda;
    }

    /**
     * Apagar encomenda
     */
    public function destroy(Encomenda $encomenda)
    {
        $encomenda->delete();
        return response()->json(['success' => true]);
    }

    /**
     * Listar encomendas por cliente
     */
    public function porCliente($id)
    {
        return Encomenda::where('id_cliente', $id)->get();
    }

    public function porClienteComItens($id)
    {
    return Encomenda::where('id_cliente', $id)
        ->with('itens')
        ->get();
    }

    public function definirTempo(Request $request, $id)
{
    $encomenda = Encomenda::findOrFail($id);

    $encomenda->tempo_estimado = $request->tempo_estimado;
    $encomenda->save();

    return response()->json([
        'success' => true,
        'tempo_estimado' => $encomenda->tempo_estimado
    ]);
}
}