package me.bpxdevjr.library.exceptions

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ApiException::class)
    fun handleApiException(exception: ApiException): ResponseEntity<Map<String, String>> {
        return ResponseEntity
            .status(exception.status)
            .body(mapOf("error" to (exception.message ?: "An error occurred")))
    }
}