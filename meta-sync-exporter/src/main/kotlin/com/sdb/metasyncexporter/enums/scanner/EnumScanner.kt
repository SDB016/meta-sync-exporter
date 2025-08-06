package com.sdb.metasyncexporter.enums.scanner

import org.reflections.Reflections
import org.reflections.scanners.Scanners
import org.reflections.util.ClasspathHelper
import org.reflections.util.ConfigurationBuilder
import org.reflections.util.FilterBuilder

object EnumScanner {
    fun findAllEnumsInClasspath(): List<Class<out Enum<*>>> {
        val urls = ClasspathHelper.forClassLoader()
        val config = ConfigurationBuilder()
            .setUrls(urls)
            .filterInputsBy(FilterBuilder().includePackage(""))
            .setScanners(Scanners.SubTypes)

        val reflections = Reflections(config)

        return reflections.getSubTypesOf(Enum::class.java)
            .filter { it.isEnum }
    }
}