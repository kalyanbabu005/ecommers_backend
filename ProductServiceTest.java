package com.ecommerce.service;

import com.ecommerce.model.Product;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void searchProductsShouldReturnMatchingPage() {
        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.99"));

        @SuppressWarnings("null")
        Page<Product> expectedPage = new PageImpl<>(List.of(product));
        when(productRepository.searchProducts(eq("laptop"), isNull(), isNull(), isNull(), any())).thenReturn(expectedPage);

        Page<Product> result = productService.searchProducts("laptop", null, null, null, PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        verify(productRepository).searchProducts(eq("laptop"), isNull(), isNull(), isNull(), any());
    }
}
