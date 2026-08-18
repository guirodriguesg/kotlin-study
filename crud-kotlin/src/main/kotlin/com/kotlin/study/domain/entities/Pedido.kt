package com.kotlin.study.domain.entities

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.Random
import java.util.UUID

@Entity
@Table(name = "PEDIDO")
class Pedido(
    @Column(name = "NOME_CLIENTE") var nomeCliente: String,
    @Column(name = "NOME_PRODUTO") var nomeProduto: String,
    @Column(name = "VALOR") var valor: BigDecimal,
    @Column(name = "QUANTIDADE") var quantidade: Int,
    @Column(name = "STATUS") @Enumerated(EnumType.STRING)  var status: STATUS,
    @Column(name = "DT_CRIACAO") val dtCriacao: LocalDateTime,
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null
)

enum class STATUS {
    PENDENTE, PROCESSANDO, CONCLUIDO, CANCELADO;

    companion object {
        fun statusEmAberto() = listOf(PENDENTE, PROCESSANDO)
    }
}
