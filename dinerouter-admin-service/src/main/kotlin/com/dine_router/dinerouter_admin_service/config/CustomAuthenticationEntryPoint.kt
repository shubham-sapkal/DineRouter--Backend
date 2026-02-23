package com.dine_router.dinerouter_admin_service.config

import com.dine_router.dinerouter_admin_service.common.ApiResponse
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.MediaType
import org.springframework.http.HttpStatus
import org.springframework.security.core.AuthenticationException
import org.springframework.security.web.AuthenticationEntryPoint
import org.springframework.stereotype.Component

@Component
class CustomAuthenticationEntryPoint(
    private val objectMapper: ObjectMapper
): AuthenticationEntryPoint {

    override fun commence(
        request: HttpServletRequest?,
        response: HttpServletResponse?,
        authException: AuthenticationException?
    ) {
        val apiResponse = ApiResponse<Nothing>(
            status = HttpServletResponse.SC_UNAUTHORIZED,
            message = authException?.message ?: "Invalid Or Expired Token",
            result = null
        )

        response?.status = HttpServletResponse.SC_UNAUTHORIZED
        response?.contentType = MediaType.APPLICATION_JSON_VALUE
        response?.writer?.write(objectMapper.writeValueAsString(apiResponse))
    }

}