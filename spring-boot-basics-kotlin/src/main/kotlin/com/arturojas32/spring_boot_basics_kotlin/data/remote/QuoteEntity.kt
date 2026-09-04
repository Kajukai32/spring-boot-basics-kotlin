package com.arturojas32.spring_boot_basics_kotlin.data.remote

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import java.time.Instant

@Entity
@Table(name = "remote_quotes")
class QuoteEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(nullable = false)
    val content: String = "",

    @Column(nullable = false)
    val author: String = "Jhon Doe",

    @CreationTimestamp
    val creationDate: Instant = Instant.now(),
)