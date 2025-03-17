package be.kdg.integration4.evalebike.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.ignoringRequestMatchers("/addArduino", "/editSensor", "/deleteSensor", "/api/**", "/admin/**", "/webjars/**", "/css/**", "/javascript/**", "/images/**"))
                .authorizeHttpRequests(auth -> auth
                        // Allow static resources and webjars without authentication
                        .requestMatchers("/Login", "/Signup", "js", "/webjars/**", "/css/**", "/js/**").permitAll()

                        // Protected endpoints
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/dashboard", "/liveData", "/pretest").authenticated()
                )
                .formLogin(formLogin -> formLogin
                        .loginPage("/Login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/Login?error")
                        .permitAll()
                );

        return http.build();
    }
}
