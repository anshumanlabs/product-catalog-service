package com.shopora.catalog.product;

import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ProductDataLoader implements CommandLineRunner {
    private final ProductRepository repo;

    public ProductDataLoader(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return;
        }
        repo.save(new Product("Premium Black Hoodie", "FSH-001",
                "Premium quality oversized hoodie with a comfortable fit.", "Fashion",
                new BigDecimal("1499.00"), 8));
        repo.save(new Product("Minimal White T-Shirt", "FSH-002",
                "Soft, breathable cotton t-shirt for everyday wear.", "Fashion",
                new BigDecimal("799.00"), 24));
        repo.save(new Product("Noise Cancelling Headphones", "ELE-001",
                "Over-ear wireless headphones with active noise cancellation.", "Electronics",
                new BigDecimal("8999.00"), 15));
        repo.save(new Product("Smartwatch Series 5", "ELE-002",
                "Fitness-focused smartwatch with heart-rate and SpO2 tracking.", "Electronics",
                new BigDecimal("12999.00"), 12));
        repo.save(new Product("Ceramic Coffee Mug Set", "HOM-001",
                "Set of four microwave-safe ceramic coffee mugs.", "Home",
                new BigDecimal("649.00"), 30));
        repo.save(new Product("Ergonomic Office Chair", "HOM-002",
                "Lumbar-support mesh office chair with adjustable armrests.", "Home",
                new BigDecimal("18999.00"), 6));
        repo.save(new Product("Vitamin C Face Serum", "BEA-001",
                "Brightening vitamin C serum for glowing skin.", "Beauty",
                new BigDecimal("1199.00"), 40));
        repo.save(new Product("Running Shoes", "SPO-001",
                "Lightweight cushioned running shoes for road training.", "Sports",
                new BigDecimal("5499.00"), 18));
        repo.save(new Product("Stainless Steel Water Bottle", "SPO-002",
                "Insulated stainless steel water bottle, keeps drinks cold 24h.", "Sports",
                new BigDecimal("799.00"), 50));
        repo.save(new Product("Bluetooth Speaker", "ELE-003",
                "Portable waterproof Bluetooth speaker with deep bass.", "Electronics",
                new BigDecimal("2999.00"), 22));
    }
}
