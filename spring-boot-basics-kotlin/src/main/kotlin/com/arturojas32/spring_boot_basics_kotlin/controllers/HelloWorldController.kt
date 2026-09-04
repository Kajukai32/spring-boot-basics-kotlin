package com.arturojas32.spring_boot_basics_kotlin.controllers

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloWorldController {

 @GetMapping
    open fun helloWorld() = "Hello it's a me, Mario"
}