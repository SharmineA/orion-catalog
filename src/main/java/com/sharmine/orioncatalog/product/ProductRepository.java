package com.sharmine.orioncatalog.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySkuIgnoreCase(String sku);

    @Query("""
            select p from Product p
            where p.published = true
              and (:categorySlug is null or p.category.slug = :categorySlug)
              and (
                    :q is null
                    or lower(p.name) like lower(concat('%', :q, '%'))
                    or lower(p.sku) like lower(concat('%', :q, '%'))
                    or lower(p.summary) like lower(concat('%', :q, '%'))
                  )
            """)
    Page<Product> search(
            @Param("q") String q,
            @Param("categorySlug") String categorySlug,
            Pageable pageable
    );
}
