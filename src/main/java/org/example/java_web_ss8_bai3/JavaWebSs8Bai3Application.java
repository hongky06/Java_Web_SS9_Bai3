package org.example.java_web_ss8_bai3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class JavaWebSs8Bai3Application extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(JavaWebSs8Bai3Application.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(JavaWebSs8Bai3Application.class, args);
    }
}