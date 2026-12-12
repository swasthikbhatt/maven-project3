package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@ComponentScan(basePackages = "org.example") // Scans all components like @Repository, @Service, @RestController and all.
@EnableWebMvc // This will activate @GetMapping, @PostMapping and all.
public class WebConfig
{
}