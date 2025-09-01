package com.kot.testkot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class TestkotApplication

fun main(args: Array<String>) {
    runApplication<TestkotApplication>(*args)
}
