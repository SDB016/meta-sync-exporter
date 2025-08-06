package com.sdb.metasyncexporter

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MetaSyncExporterApplication

fun main(args: Array<String>) {
    runApplication<MetaSyncExporterApplication>(*args)
}
