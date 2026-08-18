package com.kotlin.study.service

import com.kotlin.study.controller.request.PedidoRequest
import com.kotlin.study.controller.response.PedidoResponse
import com.kotlin.study.domain.entities.Pedido
import com.kotlin.study.domain.entities.STATUS
import com.kotlin.study.exceptions.pedido.PedidoNotFound
import com.kotlin.study.mappers.PedidoMapper
import com.kotlin.study.repository.PedidoRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class PedidoService(
    private val logger: Logger = LoggerFactory.getLogger(PedidoService::class.java),
    private val pedidoRepository: PedidoRepository,
    private val pedidoMapper: PedidoMapper
) {

    fun buscarPedidoPorId(idPedido: UUID): Pedido {
        var pedido = pedidoRepository.findById(idPedido).orElseThrow {
            logger.error("Pedido ${idPedido} não encontrado")
            throw PedidoNotFound()
        }
        return pedido
    }

    fun criarPedido(pedidoRequest: PedidoRequest) =
        pedidoRepository.save(pedidoMapper.toPedido(pedidoRequest))

    fun atualizarPedido(idPedido: UUID, pedidoRequest: PedidoRequest): PedidoResponse {
        logger.info("Atualizando Pedido pedido: {}", idPedido)
        val pedidoExistente = buscarPedidoPorId(idPedido)
            ?: throw PedidoNotFound()


        val pedidoParaAtualizar = pedidoMapper.toPedido(pedidoRequest).apply { id = pedidoExistente.id }

        val pedidoSalvo = pedidoRepository.save(pedidoParaAtualizar)
        logger.info("Pedido atualizado: {}", pedidoSalvo)

        return pedidoMapper.toPedidoResponse(pedidoSalvo)
    }

    fun deletarPedido(idPedido: String) =
        pedidoRepository.deleteById(UUID.fromString(idPedido))


}

