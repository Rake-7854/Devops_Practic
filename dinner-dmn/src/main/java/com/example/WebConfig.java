
package com.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import org.springframework.context.annotation.Bean;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.example.controller")
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public InternalResourceViewResolver viewResolver() {
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hiiii...................");
    	System.out.println("Hello......");
    	System.out.println("Hello......");
    	System.out.println("Hello......");
    	System.out.println("Hello......");

        InternalResourceViewResolver resolver =
                new InternalResourceViewResolver();

        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");

        return resolver;
    }
}
