package com.kotlin.study.exceptions

import java.time.LocalDateTime

data class ExceptionResponse(
    val status: Int,
    val message: String,
    val timestamp: LocalDateTime = LocalDateTime.now()
)
