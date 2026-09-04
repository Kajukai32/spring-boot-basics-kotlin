package com.arturojas32.spring_boot_basics_kotlin.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "quotes")
data class QuotesConfig(
    val search: SearchConfig,
    val validation: ValidationConfig
) {
    data class SearchConfig(
        val ignoreCase: Boolean = false,
        val minLength: Int = 5,
    )

    data class ValidationConfig(
        val minContentLength: Int = 6,
        val maxContentLength: Int = 500,
        val requiredAuthor: Boolean = true,
        val allowedCategories: Set<String> = emptySet<String>(),
    )
}
