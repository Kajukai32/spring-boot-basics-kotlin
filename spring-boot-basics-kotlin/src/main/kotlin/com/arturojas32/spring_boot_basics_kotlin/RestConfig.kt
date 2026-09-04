package com.arturojas32.spring_boot_basics_kotlin

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.web.client.ResponseErrorHandler
import org.springframework.web.client.RestTemplate

@Configuration
class RestConfig {

    @Bean
    @Primary
    //primary indicates that this instance of the class should be injected if the app asks for RestConfig, unless restTemplate2 is the name of the param/field
    fun restTemplate(): RestTemplate {
        return RestTemplate().apply {
            errorHandler = ResponseErrorHandler { response ->
                response.body.use { r ->
                    r.readBytes().decodeToString().startsWith("ERROR ")
                }
            }

        }
    }

    @Bean
    fun restTemplate2(): RestTemplate {
        return RestTemplate().apply {
            errorHandler = ResponseErrorHandler { response ->
                response.body.use { r ->
                    r.readBytes().decodeToString().startsWith("TIME")
                }
            }

        }
    }
}