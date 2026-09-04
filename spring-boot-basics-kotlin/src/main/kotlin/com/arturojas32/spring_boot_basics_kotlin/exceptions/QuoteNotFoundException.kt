package com.arturojas32.spring_boot_basics_kotlin.exceptions

import org.springframework.web.bind.annotation.ExceptionHandler

class QuoteNotFoundException(private val id: Long) : RuntimeException(
    "A quote with the id '$id' wasn't found"
)