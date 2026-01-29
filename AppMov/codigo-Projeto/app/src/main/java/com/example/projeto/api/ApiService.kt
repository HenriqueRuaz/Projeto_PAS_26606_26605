package com.example.projeto.api

import com.example.projeto.model.Cliente
import com.example.projeto.model.ClienteResponse
import com.example.projeto.model.Encomenda
import com.example.projeto.model.EncomendaRequest
import com.example.projeto.model.Menu
import com.example.projeto.model.Produto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    // ---------- CLIENTE ----------

    @POST("register")
    suspend fun register(@Body cliente: Cliente): Cliente

    @POST("login")
    suspend fun login(@Body body: Map<String, String>): Cliente

    @POST("recover")
    suspend fun recoverPassword(@Body body: Map<String, String>)

    @GET("clientes/{id_cliente}")
    suspend fun getClienteById(@Path("id_cliente") idCliente: Int): ClienteResponse

    // ---------- PRODUTOS / MENUS ----------

    @GET("produtos")
    suspend fun getProdutos(): List<Produto>

    @GET("menus")
    suspend fun getMenus(): List<Menu>

    // ---------- ENCOMENDAS ----------

    @POST("encomendas")
    suspend fun criarEncomenda(@Body body: EncomendaRequest): Encomenda

    @GET("clientes/{id_cliente}/encomendas")
    suspend fun getEncomendasByCliente(
        @Path("id_cliente") idCliente: Int
    ): List<Encomenda>

    @PUT("encomendas/{id_encomenda}")
    suspend fun atualizarEncomenda(
        @Path("id_encomenda") idEncomenda: Int,
        @Body body: Map<String, Any>
    ): Encomenda

    @DELETE("encomendas/{id_encomenda}")
    suspend fun removerEncomenda(
        @Path("id_encomenda") idEncomenda: Int
    )

    @GET("encomendas/cliente/{id}/com-itens")
    suspend fun getEncomendasComItens(@Path("id") id: Int): List<Encomenda>

    @PUT("encomendas/{id}/definir-tempo")
    suspend fun definirTempo(
        @Path("id") id: Int,
        @Body body: Map<String, String>
    ): Encomenda

}