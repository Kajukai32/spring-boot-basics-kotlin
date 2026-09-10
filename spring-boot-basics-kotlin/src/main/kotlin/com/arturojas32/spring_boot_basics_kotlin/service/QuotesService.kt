package com.arturojas32.spring_boot_basics_kotlin.service

import com.arturojas32.spring_boot_basics_kotlin.config.QuotesConfig
import com.arturojas32.spring_boot_basics_kotlin.data.local.QuoteDto
import com.arturojas32.spring_boot_basics_kotlin.exceptions.QuoteNotFoundException
import com.arturojas32.spring_boot_basics_kotlin.repository.QuoteRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service

@Service
class QuotesService(
    private val quotesRepository: QuoteRepository,
    @param:Value($$"${MY_CUSTOM_ENV_VARIABLE}") private val customEnvVar: String,
    private val quotesConfig: QuotesConfig
) {
    init {
        println("Spring Boot backend running in custom environment variable:  $customEnvVar")
        println(quotesConfig)
    }

    fun getQuotes(query: String?): List<QuoteDto> {

        return if (query != null) {
            quotesRepository.searchQueries(query).map { it.toDto() }
        } else {
            quotesRepository
                .findAll()
                .map { quoteEntity -> quoteEntity.toDto() }
            //you could .filter here, but it will charge the local with all the quotes, and just then filter it, ask for the list filtered instead
        }
    }

    fun insertQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository.save(quote.toEntity().apply { this.id = 0 }).toDto()
    }

    fun updateQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository.save(quote.toEntity()).toDto()
    }

    fun deleteQuote(id: Long) {

        quotesRepository.deleteById(id)

//        return if (quotesRepository.deleteQuote(id) != null) {
//            //??//
//        } else {
//            throw QuoteNotFoundException(id)
//        }
    }
}










