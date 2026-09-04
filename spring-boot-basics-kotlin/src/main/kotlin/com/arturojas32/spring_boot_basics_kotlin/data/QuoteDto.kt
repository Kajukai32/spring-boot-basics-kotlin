package com.arturojas32.spring_boot_basics_kotlin.data

import com.arturojas32.spring_boot_basics_kotlin.Password
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.Pattern
import org.hibernate.validator.constraints.Length


data class QuoteDto(
    @field:Length(min = 5, max = 255, message = "the quote content length must be between 5 and 255")
    val content: String,
    @field:Min(1)
    val id: Long,
    @field:Pattern(
        regexp = "^\\s*\\S+(?:\\s+\\S+)+\\s*\$",
        message = "author must at least consists of a first and last name"
    )
    val author: String,
//    @field:Password
//    val password: String,
)
