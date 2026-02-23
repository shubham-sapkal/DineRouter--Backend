package com.dine_router.dinerouter_admin_service.common

data class ApiResponse<T> (
    val status: Int,
    val message: String,
    val result: T?
)