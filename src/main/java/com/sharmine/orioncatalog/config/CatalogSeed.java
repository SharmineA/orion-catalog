package com.sharmine.orioncatalog.config;

import com.sharmine.orioncatalog.category.Category;
import com.sharmine.orioncatalog.category.CategoryRepository;
import com.sharmine.orioncatalog.product.Product;
import com.sharmine.orioncatalog.product.ProductRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CatalogSeed implements ApplicationRunner {

    private final CategoryRepository categories;
    private final ProductRepository products;

    public CatalogSeed(CategoryRepository categories, ProductRepository products) {
        this.categories = categories;
        this.products = products;
    }

    @Override
    public void run(ApplicationArguments args) {
        Category coffee = categories.save(new Category("coffee", "Coffee"));
        Category pantry = categories.save(new Category("pantry", "Pantry"));
        Category home = categories.save(new Category("home", "Home"));

        products.save(new Product(
                "ORB-001",
                "Sagada washed beans 250g",
                "Light roast from Sagada. Citrus and brown sugar. For pour over.",
                new BigDecimal("420.00"),
                48,
                coffee
        ));
        products.save(new Product(
                "ORB-002",
                "Mt. Matutum natural 250g",
                "Natural process. Ripe berry and cocoa. Espresso or moka.",
                new BigDecimal("390.00"),
                36,
                coffee
        ));
        products.save(new Product(
                "ORB-014",
                "Benguet peaberry 250g",
                "Dense peaberry lot. Honey and stone fruit.",
                new BigDecimal("480.00"),
                12,
                coffee
        ));
        products.save(new Product(
                "PAN-210",
                "Muscovado 500g",
                "Dark muscovado from Negros. For baking and coffee.",
                new BigDecimal("95.00"),
                80,
                pantry
        ));
        products.save(new Product(
                "PAN-211",
                "Coconut blossom syrup 350ml",
                "Low-GI sweetener. Use in iced lattes.",
                new BigDecimal("165.00"),
                40,
                pantry
        ));
        products.save(new Product(
                "HOM-330",
                "Abaca pour-over cloth",
                "Reusable cloth filter woven in Aklan. Fits a 02 dripper.",
                new BigDecimal("220.00"),
                25,
                home
        ));
        products.save(new Product(
                "HOM-331",
                "Stoneware mug 300ml",
                "Speckled glaze. Microwave safe.",
                new BigDecimal("350.00"),
                18,
                home
        ));
        products.save(new Product(
                "ORB-020",
                "Office box 1kg mixed",
                "Weekly office brew box. Two origins, pre-dosed 20g bags.",
                new BigDecimal("1450.00"),
                9,
                coffee
        ));
    }
}
