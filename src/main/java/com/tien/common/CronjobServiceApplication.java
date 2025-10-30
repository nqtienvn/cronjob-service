package com.tien.common;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CronjobServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CronjobServiceApplication.class, args);
    }

}
