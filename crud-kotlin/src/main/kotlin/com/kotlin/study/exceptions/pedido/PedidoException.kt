package com.kotlin.study.exceptions.pedido

sealed class PedidoException (message: String, cause: Throwable? = null):
    Exception(message, cause)