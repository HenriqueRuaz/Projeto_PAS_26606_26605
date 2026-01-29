<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Itensencomendas extends Model
{
    protected $fillable = [
        'id_encomenda',
        'id_produto',
        'id_menu',
        'quantidade',
        'preco_unitario',
    ];
}
