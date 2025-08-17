package com.exemplo.demo.api

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserDto(
    @field:NotBlank(message = "{user.name.notblank}")
    val name: String,

    @field:Email(message = "{user.email.invalid}")
    val email: String
)
