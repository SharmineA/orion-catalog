package com.sharmine.orioncatalog.product;

import com.sharmine.orioncatalog.category.Category;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 2000)
    private String summary;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal pricePhp;

    @Column(nullable = false)
    private int stock;

    @ManyToOne(optional = false)
    private Category category;

    @Column(nullable = false)
    private boolean published = true;

    protected Product() {
    }

    public Product(String sku, String name, String summary, BigDecimal pricePhp, int stock, Category category) {
        this.sku = sku;
        this.name = name;
        this.summary = summary;
        this.pricePhp = pricePhp;
        this.stock = stock;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public BigDecimal getPricePhp() {
        return pricePhp;
    }

    public int getStock() {
        return stock;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isPublished() {
        return published;
    }
}
