package com.h2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com..h2.repository")
public class StudentManagement {
    public static void main(String[] args) {
        SpringApplication.run(StudentManagement.class, args);
    }
}