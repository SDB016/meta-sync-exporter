package com.sdb.metasyncexporter.config

import com.sdb.metasyncexporter.enums.controller.MetaEnumController
import com.sdb.metasyncexporter.enums.service.EnumExporterService
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration(proxyBeanMethods = false)
class MetaEnumAutoConfig {
    @Bean
    @ConditionalOnMissingBean
    fun enumExporterService(): EnumExporterService = EnumExporterService()

    @Bean
    @ConditionalOnMissingBean
    fun metaEnumController(enumExporterService: EnumExporterService): MetaEnumController =
        MetaEnumController(enumExporterService)
}