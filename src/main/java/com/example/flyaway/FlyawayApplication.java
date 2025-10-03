package com.example.flyaway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class FlyawayApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlyawayApplication.class, args);
    }
}

