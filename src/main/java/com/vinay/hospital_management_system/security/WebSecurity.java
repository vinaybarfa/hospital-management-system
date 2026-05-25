package com.vinay.hospital_management_system.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

@Configuration
@RequiredArgsConstructor
@Slf4j
@EnableMethodSecurity
public class WebSecurity {

    int i = Integer.MAX_VALUE;

    private final PasswordEncoder passwordEncoder;
    private final JwtFilter jwtFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(configurer->configurer.disable()) // we do not want csrf security
                        .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // we do not want session security
                        .authorizeHttpRequests(auth->auth.requestMatchers("/public/**","/auth/**").permitAll()
                        .anyRequest().authenticated())
                        .oauth2Login(oauth -> oauth.failureHandler(new AuthenticationFailureHandler() {
                            @Override
                            public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
                                log.error("OAuth error : {}",exception.getMessage());
                            }
                        }).successHandler(oAuth2SuccessHandler)
                        )
                        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
//                        .requestMatchers("/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/doctor/**").hasAnyRole("ADMIN","DOCTOR"))
//                .formLogin(Customizer.withDefaults());
        return httpSecurity.build();
    }


}
