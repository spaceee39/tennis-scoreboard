package com.spaceee39.tennis_scoreboard.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableWebMvc
@Configuration
@ComponentScan({
        "com.spaceee39.tennis_scoreboard.service",
        "com.spaceee39.tennis_scoreboard.repository",
        "com.spaceee39.tennis_scoreboard.controller"
})
public class WebConfig implements WebMvcConfigurer {
}
