package be.kdg.integration4.evalebike.configuration;

import be.kdg.integration4.evalebike.configuration.security.CustomAuthenticationSuccessHandler;
import be.kdg.integration4.evalebike.configuration.security.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationSuccessHandler customAuthenticationSuccessHandler() {
        return new CustomAuthenticationSuccessHandler();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder
                .userDetailsService(customUserDetailsService) // Ensure database authentication
                .passwordEncoder(passwordEncoder());
        return authBuilder.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return customUserDetailsService; // Ensure that authentication is database-based
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/Login", "/Signup", "/webjars/**", "/css/**", "/js/**", "/set-password", "/set-password/**" ).permitAll()
                        .requestMatchers("/public/**", "/webjars/**", "/css/**", "/js/**", "/qr/**").permitAll() /// Public Access page anyone can access this page
//                        .requestMatchers("/qr/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMINISTRATOR")
                        .requestMatchers("/technician/**").hasRole("TECHNICIAN") // Only TECHNICIAN role can access
                        // ADD OTHER ROLES OVER HERE LIKE SUPER_ADMIN, FOLLOW THE PATTERN ABOVE SO THAT /superadmin/**. hasRole("SUPERADMIN")
                        .requestMatchers("/superAdmin/**").hasRole("SUPERADMIN")
                        .requestMatchers("/customer/customerDashboard").hasRole("CUSTOMER")
                                .requestMatchers("/customer/report/**" , "/customer/report/comparison/**").permitAll()
                        .requestMatchers("/api/testreports/**").permitAll()
                        .anyRequest().authenticated()

                )
                .logout(logout -> logout.
                        logoutUrl("/logout")
                        .logoutSuccessUrl("/Login")
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .formLogin(formLogin -> formLogin
                        .loginPage("/Login")
                        .successHandler(customAuthenticationSuccessHandler())
                        .failureUrl("/Login?error")
                        .permitAll()
                );

        return http.build();
    }
}
