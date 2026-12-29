package com.example.systeminitbackend.presentation.common

import com.example.systeminitbackend.system.domain.common.DomainException
import org.springframework.context.MessageSource
import org.springframework.data.core.PropertyReferenceException
import org.springframework.http.HttpStatus
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.util.Locale

@RestControllerAdvice
class GlobalExceptionHandler(
    private val messageSource: MessageSource,
) {

    @ExceptionHandler(DomainException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleDomain(e: DomainException, locale: Locale): ErrorResponse =
        ErrorResponse(code = e.code, message = messageSource.getMessage(e.code, arrayOf(*e.args), locale))

    @ExceptionHandler(NoSuchElementException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleNotFound(e: NoSuchElementException, locale: Locale): ErrorResponse =
        ErrorResponse(
            code = "NOT_FOUND",
            message = e.message?.let { messageSource.getMessage(it, null, null, locale) }
                ?: messageSource.getMessage("api.error.notFound", null, locale),
        )

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleValidation(e: MethodArgumentNotValidException, locale: Locale): ErrorResponse =
        ErrorResponse(
            code = "INVALID_INPUT",
            message = messageSource.getMessage("api.error.invalidInput", null, locale),
            fieldErrors = e.bindingResult.fieldErrors.map {
                ErrorResponse.FieldError(
                    field = it.field,
                    message = it.defaultMessage ?: messageSource.getMessage("api.error.invalidValue", null, locale),
                )
            },
        )

    @ExceptionHandler(PropertyReferenceException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleInvalidSort(e: PropertyReferenceException, locale: Locale): ErrorResponse =
        ErrorResponse(
            code = "INVALID_SORT",
            message = messageSource.getMessage("api.error.invalidSort", arrayOf(e.propertyName), locale),
        )

    @ExceptionHandler(HttpMessageNotReadableException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleNotReadable(e: HttpMessageNotReadableException, locale: Locale): ErrorResponse =
        ErrorResponse(code = "INVALID_BODY", message = messageSource.getMessage("api.error.invalidBody", null, locale))
}
