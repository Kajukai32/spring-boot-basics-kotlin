package com.arturojas32.spring_boot_basics_kotlin

import jakarta.validation.Constraint
import jakarta.validation.Payload
import jakarta.validation.constraints.Pattern
import kotlin.reflect.KClass

@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [])
@Pattern(regexp = "^(?=.*[^A-Za-z0-9]).{8,}", message = "passwords must have a special char and longer than 7")
annotation class Password(
    val message: String = "passwords must be at least 8 characters long",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)
