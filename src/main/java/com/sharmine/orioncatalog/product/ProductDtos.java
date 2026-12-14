package com.sharmine.orioncatalog.product;

import java.math.BigDecimal;
import java.util.List;

public final class ProductDtos {

    private ProductDtos() {
    }

    public record CategoryResponse(Long id, String slug, String name) {
    }

    public record ProductResponse(
            Long id,
            String sku,
            String name,
            String summary,
            BigDecimal pricePhp,
            int stock,
            CategoryResponse category
    ) {
        static ProductResponse from(Product product) {
            return new ProductResponse(
                    product.getId(),
                    product.getSku(),
                    product.getName(),
                    product.getSummary(),
                    product.getPricePhp(),
                    product.getStock(),
                    new CategoryResponse(
                            product.getCategory().getId(),
                            product.getCategory().getSlug(),
                            product.getCategory().getName()
                    )
            );
        }
    }

    public record PageResponse<T>(List<T> items, int page, int size, long total, int totalPages) {
    }
}
