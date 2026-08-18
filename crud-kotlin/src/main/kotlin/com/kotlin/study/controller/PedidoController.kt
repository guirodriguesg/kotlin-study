package com.kotlin.study.controller

import com.kotlin.study.controller.request.PedidoRequest
import com.kotlin.study.service.PedidoService
import jakarta.annotation.Nonnull
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/v1/pedido")
class PedidoController(val pedidoService: PedidoService) {

    @GetMapping("{idPedido}")
    fun buscarPedido(@PathVariable idPedido: UUID) =
        pedidoService.buscarPedidoPorId(idPedido)

    @PostMapping
    fun criarPedido(@RequestBody pedidoRequest: PedidoRequest) =
        pedidoService.criarPedido(pedidoRequest)

    @PutMapping("{idPedido}")
    fun atualizarPedido(@PathVariable idPedido: UUID, @RequestBody pedidoRequest: PedidoRequest) =
        pedidoService.atualizarPedido(idPedido, pedidoRequest)

    @DeleteMapping("{idPedido}")
    fun deletarPedido(@PathVariable idPedido: String) =
        pedidoService.deletarPedido(idPedido)

}