package org.lessons.java.pokedex.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(request -> request
                        .requestMatchers( "/images/**", "/css/**").permitAll()
                        .requestMatchers("/create").hasAuthority("ADMIN")
                        .requestMatchers("/edit/**").hasAuthority("ADMIN")
                        .requestMatchers("/delete/**").hasAuthority("ADMIN")
                        .requestMatchers("/type/delete/**").hasAuthority("ADMIN")
                        .requestMatchers("/type/create").hasAuthority("ADMIN")
                        .requestMatchers("/type/edit/**").hasAuthority("ADMIN")
                        .requestMatchers("/", "/pokemon/**", "/type").hasAnyAuthority("USER", "ADMIN")
                        .requestMatchers("/api/**").permitAll()
                        .anyRequest().authenticated())
                .formLogin(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    DaoAuthenticationProvider authenticationProvider(DatabaseUserDetailService databaseUserDetailService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(databaseUserDetailService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }
}
