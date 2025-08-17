package com.exemplo.demo.api

import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
class UserController {

    @PostMapping
    fun create(@Valid @RequestBody userDto: UserDto): ResponseEntity<UserDto> {
        return ResponseEntity.ok(userDto)
    }
}
