package com.dine_router.dinerouter_admin_service.config

import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.core.convert.converter.Converter
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.oauth2.jwt.Jwt

class AdminFunctionJwtConverter: Converter<Jwt, Collection<GrantedAuthority>> {

    private val mapper = ObjectMapper()

    override fun convert(jwt: Jwt): Collection<GrantedAuthority> {

        val authorities = mutableListOf<GrantedAuthority>()

        // Get Claim For dinerouter_admin_functions
        val adminClaim = jwt.getClaim<Any>("dinerouter_admin_functions") ?: return emptyList()

        val adminFunctions: List<Map<String, String>> =
            mapper.convertValue(adminClaim, List::class.java) as List<Map<String, String>>


        adminFunctions.forEach {
            val roleName = it["roleName"]?.uppercase()
            val roleType = it["roleType"]?.uppercase()

            if(roleName != null)
                authorities.add(SimpleGrantedAuthority("ROLE_$roleName"))

            if(roleType != null)
                authorities.add(SimpleGrantedAuthority("PERMISSION_$roleType"))
        }


        return authorities

    }

}