package com.dine_router.dinerouter_admin_service.services

import com.dine_router.dinerouter_admin_service.exceptions.ApiException
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service

@Service
class AdminService {

    fun homeService(): String {

        if(false) {
            throw ApiException(
                HttpStatus.BAD_REQUEST,
                "Something Went Wrong. Please try again later"
            )
        }

        return "Service is Running!!"

    }

}