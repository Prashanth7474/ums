package com.ums.config;

import com.ums.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration                                 
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    
    @Autowired
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }
    
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/superadmin/login", "/api/superadmin/forgot-password", "/api/superadmin/verify-forgot-otp",
                                "/api/admin/auth/login", "/api/admin/auth/forgot-password", "/api/admin/auth/verify-otp",
                                "/api/hod/auth/login", "/api/hod/auth/forgot-password", "/api/hod/auth/verify-otp",
                                "/api/faculty/auth/login", "/api/faculty/auth/forgot-password", "/api/faculty/auth/verify-otp",
                                "/api/student/auth/login", "/api/student/auth/forgot-password", "/api/student/auth/verify-otp",
                                "/api/non-faculty/auth/login", "/api/non-faculty/auth/forgot-password", "/api/non-faculty/auth/verify-otp"
                        ).permitAll()
                        .requestMatchers(
                                "/api/superadmin/reset-password", "/api/admin/auth/reset-password",
                                "/api/hod/auth/reset-password", "/api/faculty/auth/reset-password",
                                "/api/student/auth/reset-password", "/api/non-faculty/auth/reset-password"
                        ).authenticated()
                        .requestMatchers("/api/admin/auth/register-faculty").authenticated()
                        .requestMatchers("/api/admin/auth/register-hod").authenticated()
                        .requestMatchers("/api/faculty-personal-details", "/api/faculty-personal-details/**").authenticated()
                        .requestMatchers("/api/faculty-qualification", "/api/faculty-qualification/**").authenticated()
                        .requestMatchers("/courses", "/courses/**").authenticated()
                        .requestMatchers(
                                "/api/student/auth/register",
                                "/api/student/auth/reset-password"
                                
                                
                                
                        ).authenticated()   
                        
                        .requestMatchers("POST", "/api/events").hasAnyRole("ADMIN", "HOD")
                        .requestMatchers("PUT", "/api/events/**").hasAnyRole("ADMIN", "HOD")
                        .requestMatchers("DELETE", "/api/events/**").hasAnyRole("ADMIN", "HOD")
                        .requestMatchers("GET", "/api/events/**").permitAll()

                        // Timetable endpoints
                        .requestMatchers("/api/timetable/save").hasRole("HOD")
                        .requestMatchers("/api/timetable/update").hasAnyRole("ADMIN","HOD","FACULTY")
                        .requestMatchers("/api/timetable/delete/**").hasAnyRole("ADMIN","HOD","FACULTY")
                        .requestMatchers("/api/timetable/all").hasAnyRole("ADMIN","HOD","FACULTY")
                        .requestMatchers("/api/timetable/section/**").hasAnyRole("STUDENT","ADMIN","HOD","FACULTY")

                        
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
