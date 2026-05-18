package com.example.journal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Простий і надійний префікс "file:" вказує прямо на папку uploads в корені проєкту
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}