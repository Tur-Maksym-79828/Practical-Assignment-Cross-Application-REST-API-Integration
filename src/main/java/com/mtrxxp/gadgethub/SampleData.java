package com.mtrxxp.gadgethub;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Fills an empty database so that the application has something to show. */
@Component
@ConditionalOnProperty("app.sample-data")
public class SampleData implements ApplicationRunner {

    private final ProductRepository repository;

    public SampleData(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                product("Mechanical Keyboard", "Compact 75% layout with hot-swappable switches", "349.00", 12),
                product("Wireless Mouse", "Silent clicks, USB-C charging", "129.99", 30),
                product("USB-C Hub", "7-in-1: HDMI, Ethernet, SD card and USB ports", "189.50", 8),
                product("Laptop Stand", "Adjustable aluminium stand", "99.00", 0)));
    }

    private static Product product(String name, String description, String price, int quantity) {
        return new Product(new ProductRequest(name, description, new BigDecimal(price), "PLN", quantity));
    }
}
