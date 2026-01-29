<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Encomenda extends Model
{
    protected $fillable = [
        'id_cliente',
        'total',
        'tempo_estimado'
    ];
    public function itens()
    {
    return $this->hasMany(\App\Models\Itensencomendas::class, 'id_encomenda');
    }
}