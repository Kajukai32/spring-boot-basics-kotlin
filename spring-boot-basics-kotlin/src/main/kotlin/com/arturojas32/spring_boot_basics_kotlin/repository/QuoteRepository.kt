package com.arturojas32.spring_boot_basics_kotlin.repository

import com.arturojas32.spring_boot_basics_kotlin.data.local.QuoteDto
import com.arturojas32.spring_boot_basics_kotlin.data.remote.QuoteEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

interface QuoteRepository : JpaRepository<QuoteEntity, Long> {

    fun findByContentContainingIgnoreCase(query: String): List<QuoteEntity>

    @Query("""
    SELECT q
    FROM QuoteEntity q
    WHERE q.content LIKE '%' || :query || '%'
    """)
    fun searchQueries(query : String): List<QuoteEntity>

// this was once the mock repo, if you want to use it, ensure to add the @Repository on top of the class, not the interface(so change the signature for class),
// besides you may have to remove the returned instance
//    private val quotes = mutableListOf<QuoteDto>()
//
//    fun loadQuotes(): List<QuoteDto> = quotes
//
//    fun insertQuote(quote: QuoteDto): QuoteDto {
//        quotes.add(quote)
//        return quote
//    }
//
//    fun updateQuote(quote: QuoteDto): QuoteDto {
//        val index = quotes.indexOfFirst { q -> q.id == quote.id }
//        quotes[index] = quote
//        return quote
//    }
//
//    fun deleteQuote(id: Long): QuoteDto? {
//
//        val quoteToDelete = quotes.find { q -> q.id == id }
//
//        return if (quoteToDelete != null) {
//            quotes.remove(quoteToDelete)
//            quoteToDelete
//        } else {
//            null
//        }
//    }
}