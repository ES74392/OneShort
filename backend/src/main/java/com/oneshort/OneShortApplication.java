package com.oneshort;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OneShortApplication {

    public static void main(String[] args) {
        SpringApplication.run(OneShortApplication.class, args);
    }
}
