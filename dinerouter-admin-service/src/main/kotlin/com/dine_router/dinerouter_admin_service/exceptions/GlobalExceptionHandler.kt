package com.dine_router.dinerouter_admin_service.exceptions

import com.dine_router.dinerouter_admin_service.common.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authorization.AuthorizationDeniedException
import org.springframework.web.ErrorResponse
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ApiException::class)
    fun handleApiException(e: ApiException): ResponseEntity<ApiResponse<Nothing>> {
        val response = ApiResponse(
            status = e.status.value(),
            message = e.message,
            result = null
        )

        return ResponseEntity.status(e.status).body(response)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(e: MethodArgumentNotValidException): ResponseEntity<ApiResponse<Nothing>> {
        val errorMessage = e.bindingResult
            .fieldErrors
            .joinToString(", ") { "${it.field}: ${it.defaultMessage} " }

        val response = ApiResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            message = errorMessage,
            result = null
        )

        return ResponseEntity.status(response.status).body(response)

    }

    @ExceptionHandler(AuthorizationDeniedException::class)
    fun handleAuthorizationDenied(ex: AuthorizationDeniedException): ResponseEntity<ApiResponse<Nothing>> {

        val response = ApiResponse(
            status = HttpStatus.FORBIDDEN.value(),
            message = ex.message ?: "You do not have permission to access this resource",
            result =  null
        )

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response)

    }

    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<ApiResponse<Nothing>> {

        println( "[Exception] ${ex.message}" )

        ex.printStackTrace()

        val response = ApiResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            message = "Internal Server Error",
            result = null
        )

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).body(response)

    }

}