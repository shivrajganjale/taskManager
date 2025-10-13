package com.TaskManager.TaskManager.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@EnableWebSecurity
@Configuration
public class SpringSecurity {
    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public static PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    //configure SecurityFilterChain
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests((authorize)->
                        authorize.requestMatchers("/register/**").permitAll()
                                .requestMatchers("/index").permitAll()
                                .requestMatchers("/tasks").permitAll()
                                .requestMatchers("/users").hasAnyRole("USER", "ADMIN")
                                .anyRequest().authenticated())
                .formLogin(login->login
                        .loginPage("/login")
                        .loginProcessingUrl("/authenticate")
                        .usernameParameter("email")
                        .defaultSuccessUrl("/users")
                        .permitAll())

                .logout(logout -> logout
                        .logoutUrl("/logout")               //
                        .logoutSuccessUrl("/login?logout")  // redirect after logout
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                );
        return http.build();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder builder)throws Exception{
        builder.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
    }
}
