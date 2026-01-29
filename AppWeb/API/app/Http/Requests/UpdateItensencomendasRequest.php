<?php

namespace App\Http\Requests;

use Illuminate\Foundation\Http\FormRequest;

class UpdateItensencomendasRequest extends FormRequest
{
    /**
     * Determine if the user is authorized to make this request.
     */
    public function authorize(): bool
    {
        return true;
    }

    /**
     * Get the validation rules that apply to the request.
     *
     * @return array<string, \Illuminate\Contracts\Validation\ValidationRule|array<mixed>|string>
     */
    public function rules(): array
    {
        return [
            'id_encomenda' => 'required|integer',
            'id_produto' => 'required|integer',
            'id_menu' => 'required|integer',
            'quantidade' => 'required|numeric|max:1000',
            'preco_unitario' => 'required|numeric|max:1000'
            
        ];
    }
}
