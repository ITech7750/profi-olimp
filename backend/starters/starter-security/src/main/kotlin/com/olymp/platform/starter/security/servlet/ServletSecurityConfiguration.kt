package com.olymp.platform.starter.security.servlet

import com.olymp.platform.starter.security.config.JwtProperties
import com.olymp.platform.starter.security.config.SecurityProperties
import com.olymp.platform.starter.security.current.CurrentUserArgumentResolver
import com.olymp.platform.starter.security.current.CurrentUserProvider
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.http.HttpMethod
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.Customizer
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
@EnableMethodSecurity
@ConditionalOnClass(HttpSecurity::class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@EnableConfigurationProperties(value = [SecurityProperties::class, JwtProperties::class])
class ServletSecurityConfiguration(
    private val securityProperties: SecurityProperties,
    private val currentUserProvider: CurrentUserProvider,
) : WebMvcConfigurer {

    @Bean
    fun securityFilterChain(
        http: HttpSecurity,
        jwtAuthenticationFilter: JwtAuthenticationFilter,
    ): SecurityFilterChain {
        http
            .csrf { it.disable() }
            .cors(Customizer.withDefaults())
            .httpBasic { it.disable() }
            .formLogin { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .authorizeHttpRequests { authorize ->
                if (!securityProperties.enabled) {
                    authorize.anyRequest().permitAll()
                } else {
                    authorize.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                    securityProperties.permitAll.forEach { pattern ->
                        authorize.requestMatchers(pattern).permitAll()
                    }
                    authorize.anyRequest().authenticated()
                }
            }
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter::class.java)
            .exceptionHandling(Customizer.withDefaults())

        return http.build()
    }

    @Bean
    fun jwtAuthenticationFilter(
        jwtTokenService: com.olymp.platform.starter.security.jwt.JwtTokenService,
    ): JwtAuthenticationFilter = JwtAuthenticationFilter(jwtTokenService)

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    override fun addArgumentResolvers(argumentResolvers: MutableList<org.springframework.web.method.support.HandlerMethodArgumentResolver>) {
        argumentResolvers.add(CurrentUserArgumentResolver(currentUserProvider))
    }
}
