package com.sharmine.orioncatalog.product;

import com.sharmine.orioncatalog.category.CategoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogController {

    private final ProductRepository products;
    private final CategoryRepository categories;

    public CatalogController(ProductRepository products, CategoryRepository categories) {
        this.products = products;
        this.categories = categories;
    }

    @GetMapping("/categories")
    public List<ProductDtos.CategoryResponse> categories() {
        return categories.findAll().stream()
                .map(category -> new ProductDtos.CategoryResponse(category.getId(), category.getSlug(), category.getName()))
                .toList();
    }

    @GetMapping("/products")
    public ProductDtos.PageResponse<ProductDtos.ProductResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size
    ) {
        String query = blankToNull(q);
        String slug = blankToNull(category);
        Page<Product> result = products.search(
                query,
                slug,
                PageRequest.of(page, Math.min(size, 50), Sort.by("name"))
        );
        return new ProductDtos.PageResponse<>(
                result.getContent().stream().map(ProductDtos.ProductResponse::from).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    @GetMapping("/products/{sku}")
    public ProductDtos.ProductResponse bySku(@PathVariable String sku) {
        return products.findBySkuIgnoreCase(sku)
                .map(ProductDtos.ProductResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "SKU was not found"));
    }

    @GetMapping("/health")
    public java.util.Map<String, String> health() {
        return java.util.Map.of("status", "ok");
    }

    private static String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
