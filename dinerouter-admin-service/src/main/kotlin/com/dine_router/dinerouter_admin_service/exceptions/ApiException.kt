package com.dine_router.dinerouter_admin_service.exceptions

import org.springframework.http.HttpStatus

class ApiException (
    val status: HttpStatus,
    override val message: String
) : RuntimeException(message)