package com.example.systeminitbackend.config

import com.example.systeminitbackend.infrastructure.security.LocalPasswordEncoder
import com.example.systeminitbackend.system.domain.layer0.account.PasswordEncoder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * 계정 도메인이 쓰는 PasswordEncoder 구현체를 정한다.
 *
 * 현재는 Spring Security 의존성이 없어 LocalPasswordEncoder를 쓴다.
 * Security 모듈(spring-security-crypto)을 넣을 때 이 빈을
 * PasswordEncoderFactories.createDelegatingPasswordEncoder()에 위임하는 구현으로 바꾸고 LocalPasswordEncoder는 삭제한다.
 */
@Configuration
class PasswordEncoderConfig {

    @Bean
    fun passwordEncoder(): PasswordEncoder = LocalPasswordEncoder()
}
