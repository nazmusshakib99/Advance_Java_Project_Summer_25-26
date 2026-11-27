package com.data.disaster_relief.Auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.JdbcUserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final Logger logger =
            LoggerFactory.getLogger(SecurityConfig.class);



    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            DataSource dataSource) {

        JdbcUserDetailsManager users =
                new JdbcUserDetailsManager(dataSource);



        users.setUsersByUsernameQuery(
                "SELECT username, password, enabled " +
                        "FROM users " +
                        "WHERE username = ?"
        );



        users.setAuthoritiesByUsernameQuery(
                "SELECT username, authority " +
                        "FROM authorities " +
                        "WHERE username = ?"
        );


        return users;
    }



    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http


                .csrf(csrf -> csrf.disable())


                .httpBasic(Customizer.withDefaults())



                .authorizeHttpRequests(auth -> auth


                        .requestMatchers(
                                "/api/citizen/auth/register",
                                "/api/auth/logout-success"
                        )
                        .permitAll()



                        .requestMatchers(
                                "/api/citizen/**"
                        )
                        .hasRole("CITIZEN")



                        .requestMatchers(
                                "/api/coordinator/**"
                        )
                        .hasRole("RELIEF_COORDINATOR")



                        .requestMatchers(
                                "/api/admin/**"
                        )
                        .hasRole("ADMINISTRATOR")


                        .anyRequest()
                        .authenticated()
                )



                .sessionManagement(session -> session

                        .sessionCreationPolicy(
                                SessionCreationPolicy.IF_REQUIRED
                        )

                        .sessionFixation(
                                fixation ->
                                        fixation.migrateSession()
                        )

                        .maximumSessions(1)
                )



                .logout(logout -> logout

                        .logoutUrl(
                                "/api/logout"
                        )

                        .invalidateHttpSession(true)

                        .clearAuthentication(true)

                        .deleteCookies(
                                "JSESSIONID"
                        )

                        .logoutSuccessHandler(
                                (request, response, authentication) -> {

                                    response.setStatus(200);

                                    response.setContentType(
                                            "text/plain"
                                    );

                                    response.getWriter().write(
                                            "Logout successful."
                                    );
                                }
                        )

                        .permitAll()
                );


        return http.build();
    }
}