package com.bhargava.opticalshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = {
        "com.bhargava.opticalshop"
})
public class OpticalshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                OpticalshopApplication.class,
                args
        );
    }
}