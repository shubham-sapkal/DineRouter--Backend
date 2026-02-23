package com.dine_router.dinerouter_admin_service.controllers

import com.dine_router.dinerouter_admin_service.services.AdminService
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/admin")
class AdminController(
    private val adminService: AdminService,
) {

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @GetMapping("/")
    fun home(): String {
        return adminService.homeService()
    }

}