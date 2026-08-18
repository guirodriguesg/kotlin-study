package com.kotlin.study.mappers

import com.kotlin.study.controller.request.PedidoRequest
import com.kotlin.study.controller.response.PedidoResponse
import com.kotlin.study.domain.entities.Pedido
import com.kotlin.study.domain.entities.STATUS
import org.springframework.stereotype.Component

@Component
class PedidoMapper {

    fun toPedido(request: PedidoRequest) = Pedido(
        request.nomeCliente,
        request.nomeProduto,
        request.valor,
        request.quantidade,
        STATUS.PENDENTE,
        request.dtCriacao
    )

    fun toPedidoResponse(pedido: Pedido) = PedidoResponse(
        pedido.nomeCliente,
        pedido.nomeProduto,
        pedido.valor,
        pedido.quantidade,
        pedido.status.toString(),
        pedido.dtCriacao
    )
}