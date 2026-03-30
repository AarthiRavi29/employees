package com.project3.employees.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class securityConfig {

  /* @Bean
    public InMemoryUserDetailsManager userDetailsManager(){

        UserDetails john = User.builder()
                .username("john")
                .password("{noop}test123")
                .roles("Employee")
                .build();
        UserDetails marry = User.builder()
                .username("marry")
                .password("{noop}test123")
                .roles("Employee","Manager")
                .build();
        UserDetails susan = User.builder()
                .username("Susan")
                .password("{noop}test123")
                .roles("Employee","Manager","Admin")
                .build();
        return new InMemoryUserDetailsManager(john, marry, susan);

    }*/

    //Add support for JDBC...no more hard coded like above

    /*@Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){

        return  new JdbcUserDetailsManager(dataSource);
    }*/

    //the above  if we use same table and common name users and authorities table..

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){

        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        //define q query to retrive the user by user name
        jdbcUserDetailsManager.setUsersByUsernameQuery("SELECT USER_ID, PASSWORD, ACTIVE FROM SYSTEM_USERS WHERE USER_ID=?");

        //DEFINE a querry to retrive authoritie/role by username

        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("SELECT USER_ID, ROLE FROM ROLES WHERE USER_ID = ?");

        return jdbcUserDetailsManager;

    }

    /*@Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }*/

   @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
       http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers(HttpMethod.GET,"/h2-console/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/h2-console/**").permitAll()
                        .requestMatchers("/docs/**","/swagger-ui/**","/v3/api-docs/**","/swagger-ui.html").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/employees").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.POST,"/api/employees/create").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT,"/api/employees/update/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE,"/api/employees/**").hasRole("ADMIN")
                      
        );

        // use HTTP basic Authentication
        http.httpBasic(Customizer.withDefaults());

        // disable CSRF for API + Swagger access in development
        http.csrf(csrf -> csrf.disable());

        http.exceptionHandling(exceptionHandling -> exceptionHandling.authenticationEntryPoint(authenticationEntryPoint()));

        http.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()));
        return http.build();

    }

    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint(){

        return (request, response, authException) ->{
            //send 401 stats for unauthorized status without triggering a basic auth
           response.setStatus(HttpStatus.UNAUTHORIZED.value());
           response.setContentType("application/json");

           //Remove the WWW-Authentication to prevent browser popup
           response.setHeader("WWW-Authenticate","");
           response.getWriter().write("{\"error\": \"unauthorize access\" }");
        };
    }
}
