package com.arturojas32.spring_boot_basics_kotlin.controllers

import com.arturojas32.spring_boot_basics_kotlin.data.QuoteDto
import com.arturojas32.spring_boot_basics_kotlin.exceptions.QuoteNotFoundException
import com.arturojas32.spring_boot_basics_kotlin.repository.QuoteRepository
import com.arturojas32.spring_boot_basics_kotlin.service.QuotesService
import jakarta.validation.Valid
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.*
import org.springframework.web.client.RestTemplate
import org.springframework.web.server.ResponseStatusException

@Component
class Test() {
    init {
        println("declaring some class as @Component or @Service or etc, SpringBoot identify that and inject it by itself in constructors ")
    }
}

@Component
class Test2() {
    init {
        println("declaring some class as @Component or @Service or etc, SpringBoot identify that and inject it where @Autowired is annotated ")
    }
}


@RestController
@RequestMapping("/quotes")
class QuoteController(
    private val constructorInjectionTest: Test,
    private val quotesService: QuotesService,
    private val restTemplate: RestTemplate
) {
    @Autowired
    lateinit var fieldInjection: Test2

    @GetMapping
    open fun loadQuotes(
        @RequestParam("q", required = false) query: String?
    ): List<QuoteDto> {

        val quotes = quotesService.loadQuotes()
        return if (query != null) {
            quotes.filter { quote ->
                quote.content?.contains(query, ignoreCase = true) ?: false
            }
        } else {
            quotes
        }

    }


    @PostMapping
    open fun postQuote(@Valid @RequestBody quoteDto: QuoteDto): QuoteDto {
        return quotesService.insertQuote(quoteDto)

    }

    @PutMapping
    open fun putQuote(@RequestBody quoteDto: QuoteDto): QuoteDto {
        return quotesService.updateQuote(quoteDto)

    }

    @Throws(ResponseStatusException::class)
    @DeleteMapping("/{id}")
    open fun deleteQuote(
        @PathVariable("id") id: Long
    ) {
        quotesService.deleteQuote(id)
    }

}












