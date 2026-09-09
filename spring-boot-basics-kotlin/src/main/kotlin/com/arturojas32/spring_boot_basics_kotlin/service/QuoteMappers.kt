package com.arturojas32.spring_boot_basics_kotlin.service

import com.arturojas32.spring_boot_basics_kotlin.data.local.QuoteDto
import com.arturojas32.spring_boot_basics_kotlin.data.remote.QuoteEntity

fun QuoteEntity.toDto(): QuoteDto {
    return QuoteDto(
        content = this.content,
        id = this.id,
        author = this.author
    )
}
fun QuoteDto.toEntity(): QuoteEntity {
    return QuoteEntity(
        content = this.content,
        id = this.id,
        author = this.author
    )
}