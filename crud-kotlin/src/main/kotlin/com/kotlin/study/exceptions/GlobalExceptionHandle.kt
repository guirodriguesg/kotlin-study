package com.kotlin.study.exceptions

import com.kotlin.study.exceptions.pedido.PedidoNotFound
import org.springframework.http.HttpStatus
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandle {

    @ExceptionHandler(PedidoNotFound::class)
    fun pedidoNotFound(error: PedidoNotFound): ExceptionResponse {
        return ExceptionResponse(
            status = HttpStatus.NOT_FOUND.value(),
            message = error.message ?: "Pedido não encontrado"
        )

    }
    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun requisicaoMalFormatada(error: HttpMessageNotReadableException): ExceptionResponse {
        return ExceptionResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            message = error.message ?: "Requisição mal formatada"
        )

    }
}