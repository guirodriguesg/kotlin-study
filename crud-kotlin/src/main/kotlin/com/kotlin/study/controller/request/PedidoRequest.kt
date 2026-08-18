package com.kotlin.study.controller.request

import jakarta.annotation.Nonnull
import java.math.BigDecimal
import java.time.LocalDateTime

@JvmRecord
data class PedidoRequest(@Nonnull val nomeCliente: String,
                         @Nonnull val nomeProduto: String,
                         @Nonnull val valor: BigDecimal,
                         @Nonnull val quantidade: Int,
                         val dtCriacao: LocalDateTime) {
}