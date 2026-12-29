package com.example.systeminitbackend.system.domain.common

class DomainException(
    val code: String,
    vararg val args: Any,
) : RuntimeException(code)

fun requireDomain(condition: Boolean, code: String, vararg args: Any) {
    if (!condition) throw DomainException(code, *args)
}
