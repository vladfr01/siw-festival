package it.uniroma3.siw.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // come si cifrano e si confrontano le password
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // le regole del cane da guardia
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // solo gli ADMIN possono creare, programmare ed eliminare
                        .requestMatchers("/festivals/new", "/directors/new").hasRole("ADMIN")
                        .requestMatchers("/festivals/*/delete", "/festivals/*/screenings/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/festivals", "/directors").hasRole("ADMIN")
                        // per modificare una recensione bisogna aver fatto login
                        .requestMatchers("/reviews/**").authenticated()
                        // tutto il resto è pubblico
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form.permitAll())
                .logout(logout -> logout.logoutSuccessUrl("/").permitAll());
        return http.build();
    }
}
