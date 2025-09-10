package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.klu", "com.klu.controller"})
public class CicdprojectaApplication {
    public static void main(String[] args) {
        SpringApplication.run(CicdprojectaApplication.class, args);
    }
}