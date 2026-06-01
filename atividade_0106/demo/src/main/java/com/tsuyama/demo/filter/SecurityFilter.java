package com.tsuyama.demo.filter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // passa para o Spring que esta é uma classe de configuração de sistema
@EnableWebSecurity // ativa e liga a segurança do Spring Security na aplicação
public class SecurityFilter {

    @Bean // passa ao Spring para carregar e gerenciar essa configuração no início do sistema
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
        return httpSecurity.csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers(HttpMethod.GET, "/produtos").permitAll()
                            .requestMatchers(HttpMethod.POST, "/produtos").permitAll()
                            .requestMatchers(HttpMethod.DELETE, "/produtos/**").permitAll()
                            .requestMatchers(HttpMethod.GET, "/produtos/**").permitAll()
                            .anyRequest().authenticated()
                )
                .build();
    }

}
