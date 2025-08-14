package com.jomondb.expert

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ExpertApplication

fun main(args: Array<String>) {
	runApplication<ExpertApplication>(*args)
}
