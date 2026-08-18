package com.kotlin.study.controller.response

import java.math.BigDecimal
import java.time.LocalDateTime

@JvmRecord
data class PedidoResponse(val nomeCliente: String,
                         val nomeProduto: String,
                         val valor: BigDecimal,
                         val quantidade: Int,
                         val status: String,
                         val dtCriacao: LocalDateTime) {
}