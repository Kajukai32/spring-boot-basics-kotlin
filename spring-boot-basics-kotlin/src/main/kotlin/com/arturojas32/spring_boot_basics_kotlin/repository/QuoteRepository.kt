package com.arturojas32.spring_boot_basics_kotlin.repository

import com.arturojas32.spring_boot_basics_kotlin.data.local.QuoteDto
import org.springframework.stereotype.Repository

@Repository
class QuoteRepository {
    private val quotes = mutableListOf<QuoteDto>()

    fun loadQuotes(): List<QuoteDto> = quotes

    fun insertQuote(quote: QuoteDto): QuoteDto {
        quotes.add(quote)
        return quote
    }

    fun updateQuote(quote: QuoteDto): QuoteDto {
        val index = quotes.indexOfFirst { q -> q.id == quote.id }
        quotes[index] = quote
        return quote
    }

    fun deleteQuote(id: Long): QuoteDto? {

        val quoteToDelete = quotes.find { q -> q.id == id }

        return if (quoteToDelete != null) {
            quotes.remove(quoteToDelete)
            quoteToDelete
        } else {
            null
        }
    }
}