package br.mackenzie.mackleaps.wttbff.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import jakarta.servlet.http.HttpServletResponse;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(req -> req
                        .requestMatchers("/public/**", "/login", "/favicon.ico", "/error", "/me").permitAll()
                        .anyRequest().authenticated())
                .formLogin(
                        form -> form
                                .loginProcessingUrl("/login")

                                .successHandler((request, response, authentication) -> {
                                    response.setStatus(HttpServletResponse.SC_OK);
                                })

                                .defaultSuccessUrl("http://localhost:5173/", true)
                                .permitAll()

                                .failureHandler((request, response, exception) -> {
                        if (request.getSession(false) != null) {
                            request.getSession(false).invalidate();
                        }
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    }))
                .logout(log -> log
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("http://localhost:5173/")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                    .logoutSuccessHandler((request, response, authentication) ->
                        response.setStatus(HttpServletResponse.SC_OK)))

                .exceptionHandling(exception -> exception
                    // Se tentar acessar rota protegida sem estar logado, retorna 401
                    .authenticationEntryPoint((request, response, authException) -> {
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    }))

                .build();
    }


    @Bean
    public UserDetailsService userDetails() {
        UserDetails admin = User.builder()
                .username("ericdenser")
                .password("{noop}leaps")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}
