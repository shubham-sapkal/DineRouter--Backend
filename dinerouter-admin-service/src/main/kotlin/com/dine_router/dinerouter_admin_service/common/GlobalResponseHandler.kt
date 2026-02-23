package com.dine_router.dinerouter_admin_service.common

import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.core.MethodParameter
import org.springframework.http.MediaType
import org.springframework.http.converter.HttpMessageConverter
import org.springframework.http.converter.StringHttpMessageConverter
import org.springframework.http.server.ServerHttpRequest
import org.springframework.http.server.ServerHttpResponse
import org.springframework.http.server.ServletServerHttpResponse
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice

@RestControllerAdvice
class GlobalResponseHandler(
    private val objectMapper: ObjectMapper,
) : ResponseBodyAdvice<Any?> {

    override fun supports(
        returnType: MethodParameter,
        converterType: Class<out HttpMessageConverter<*>>
    ): Boolean {
        return true
    }

    override fun beforeBodyWrite(
        body: Any?,
        returnType: MethodParameter,
        selectedContentType: MediaType,
        selectedConverterType: Class<out HttpMessageConverter<*>?>,
        request: ServerHttpRequest,
        response: ServerHttpResponse
    ): Any? {

        if (body is ApiResponse<*>) return body

        val httpResponse = response as ServletServerHttpResponse
        val statusCode = httpResponse.servletResponse.status

        val apiResponse = ApiResponse(
            status = statusCode,
            message = "Success",
            result = body
        )

        // 🔥 CRITICAL FIX
        return if (selectedConverterType == StringHttpMessageConverter::class.java) {
            objectMapper.writeValueAsString(apiResponse)
        } else {
            apiResponse
        }
    }
}