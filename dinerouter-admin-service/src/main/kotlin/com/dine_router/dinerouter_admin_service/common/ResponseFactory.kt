package com.dine_router.dinerouter_admin_service.common

import org.springframework.http.HttpStatus

object ResponseFactory {

    fun<T> success(
        message: String,
        data: T,
        status: HttpStatus = HttpStatus.OK,
    ): ApiResponse<T> {
        return ApiResponse(
            status = status.value(),
            message = message,
            result = data
        )
    }

    fun successMessage(
        message: String,
        status: HttpStatus = HttpStatus.OK,
    ): ApiResponse<Nothing> {
        return ApiResponse(
            status = status.value(),
            message = message,
            result = null
        )
    }

}