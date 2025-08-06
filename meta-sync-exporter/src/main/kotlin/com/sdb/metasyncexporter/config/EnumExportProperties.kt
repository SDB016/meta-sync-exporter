package com.sdb.metasyncexporter.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "meta.sync.exporter")
class EnumExportProperties {
    var enumPackages: List<String> = mutableListOf()
}