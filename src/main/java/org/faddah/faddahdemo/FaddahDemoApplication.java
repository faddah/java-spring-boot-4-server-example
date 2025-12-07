package org.faddah.faddahdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(basePackages = "org.faddah.faddahdemo")
@EnableResilientMethods
public class FaddahDemoApplication {

    static void main(String[] args) {
        SpringApplication.run(FaddahDemoApplication.class, args);
    }

    @Retryable(
            maxRetries = 3,
            delay = 500,
            multiplier = 2,
            includes = IllegalArgumentException.class
    )
    public String foo() {
        return "value";
    }
}
