package com.ecommerce.repository;

import com.ecommerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long categoryId);

    @Query("select p from Product p where " +
            "(:keyword is null or :keyword = '' or lower(p.name) like lower(concat('%', :keyword, '%')) or lower(coalesce(p.description, '')) like lower(concat('%', :keyword, '%'))) and " +
            "(:categoryId is null or p.category.id = :categoryId) and " +
            "(:minPrice is null or p.price >= :minPrice) and " +
            "(:maxPrice is null or p.price <= :maxPrice)")
    Page<Product> searchProducts(@Param("keyword") String keyword,
                                  @Param("categoryId") Long categoryId,
                                  @Param("minPrice") BigDecimal minPrice,
                                  @Param("maxPrice") BigDecimal maxPrice,
                                  Pageable pageable);
}