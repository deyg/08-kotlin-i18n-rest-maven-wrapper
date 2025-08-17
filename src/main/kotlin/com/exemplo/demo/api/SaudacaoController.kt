package com.exemplo.demo.api

import org.springframework.context.MessageSource
import org.springframework.context.i18n.LocaleContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/saudacao")
class SaudacaoController(
    private val messageSource: MessageSource
) {

    @GetMapping
    fun hello(): String {
        val locale = LocaleContextHolder.getLocale()
        return messageSource.getMessage("saudacao.hello", null, locale)
    }

    @GetMapping("/{nome}")
    fun helloNamed(@PathVariable nome: String): String {
        val locale = LocaleContextHolder.getLocale()
        return messageSource.getMessage("saudacao.hello.named", arrayOf(nome), locale)
    }
}
