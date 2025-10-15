package com.esg.carbon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarbonCalculatorApplication {
    public static void main(String[] args) {
        SpringApplication.run(CarbonCalculatorApplication.class, args);
        System.out.println("[INFO] ESG Carbon Calculator started successfully");
    }
}
