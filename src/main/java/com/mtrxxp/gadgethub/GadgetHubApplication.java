package com.mtrxxp.gadgethub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GadgetHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(GadgetHubApplication.class, args);
    }
}
