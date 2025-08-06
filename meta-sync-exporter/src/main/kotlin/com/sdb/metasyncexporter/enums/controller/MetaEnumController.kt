package com.sdb.metasyncexporter.enums.controller

import com.sdb.metasyncexporter.enums.service.EnumExporterService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class MetaEnumController(
    private val enumExporterService: EnumExporterService
) {
    @GetMapping("/meta-sync/enums")
    fun getAllEnums(): Map<String, List<Map<String, Any>>> = enumExporterService.getAllEnumInfo()
}