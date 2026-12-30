package dev.vyomgami

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableAsync
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.cloud.openfeign.EnableFeignClients

@SpringBootApplication
@EnableAsync
@EnableScheduling
@EnableFeignClients
class VyomGamiApplication

fun main(args: Array<String>) {
    runApplication<VyomGamiApplication>(*args)
}
