package org.spring.demo.springsecuritypoc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class ProjectSecurityConfig {

    private String[] publicEndpoints = {"/notices", "/contact","/error"};
    private String[] privateEndpoints = {"/myAccount", "/myBalance", "/myLoans", "/myCards"};

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests((request) ->
                        request
                                .requestMatchers(privateEndpoints).authenticated()
                                .requestMatchers(publicEndpoints).permitAll()
                        );
        http.formLogin(fl -> fl.disable());
        http.httpBasic(hbl -> hbl.disable());
        return http.build();
    }

}
