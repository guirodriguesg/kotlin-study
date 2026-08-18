package com.kotlin.study.repository

import com.kotlin.study.domain.entities.Pedido
import org.springframework.data.repository.CrudRepository
import java.util.*

interface PedidoRepository : CrudRepository<Pedido, UUID> {
}
