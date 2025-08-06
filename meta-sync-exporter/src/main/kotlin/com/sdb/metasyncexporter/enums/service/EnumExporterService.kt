package com.sdb.metasyncexporter.enums.service

import com.sdb.metasyncexporter.enums.scanner.EnumScanner
import org.springframework.stereotype.Service

@Service
class EnumExporterService {
    val allEnums: Map<String, List<Map<String, Any>>> by lazy {
        val enums = EnumScanner.findAllEnumsInClasspath()
        enums.associate { enumClass ->
            enumClass.simpleName to enumClass.enumConstants.map { entry ->
                mapOf(
                    "name" to (entry as Enum<*>).name,
                    "ordinal" to entry.ordinal,
                )
            }
        }
    }

    fun getAllEnumInfo(): Map<String, List<Map<String, Any>>> = allEnums
}