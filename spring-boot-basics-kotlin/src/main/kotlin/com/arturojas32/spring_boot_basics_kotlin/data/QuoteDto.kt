package com.arturojas32.spring_boot_basics_kotlin.data


data class QuoteDto(
    val content: String? = null,
    val id: Long,
    val author: String
)
