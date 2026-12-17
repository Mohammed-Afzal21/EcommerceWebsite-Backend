package com.afzal.ecommerce.services;

import com.afzal.ecommerce.dto.ProductRequest;
import com.afzal.ecommerce.dto.ProductResponse;
import com.afzal.ecommerce.entity.Product;
import com.afzal.ecommerce.exception.ResourceNotFoundException;
import com.afzal.ecommerce.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void testGetAllProducts() {

        when(productRepository.findAll())
                .thenReturn(List.of());

        List<ProductResponse> result = productService.getAllProducts();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(productRepository).findAll();
    }

    @Test
    void testGetProductById() {

        Product product = new Product();
       // product.setId(1L);
        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        ProductResponse response = productService.getProductById(1L);

        assertEquals("Laptop", response.getName());
        assertEquals(new BigDecimal("50000"), response.getPrice());

        verify(productRepository).findById(1L);
    }

    @Test
    void testGetProductByIdNotFound() {

        when(productRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.getProductById(100L)
        );

        verify(productRepository).findById(100L);
    }

    @Test
    void testCreateProduct() {

        ProductRequest request = new ProductRequest();

        request.setName("Laptop");
        request.setDescription("Gaming Laptop");
        request.setPrice(new BigDecimal("50000"));
        request.setQuantity(10);

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response = productService.createProduct(request);

        assertEquals("Laptop", response.getName());
        assertEquals("Gaming Laptop", response.getDescription());
        assertEquals(new BigDecimal("50000"), response.getPrice());
        assertEquals(10, response.getQuantity());

        verify(productRepository).save(any(Product.class));
    }
    @Test
    void testSearchProducts() {

        Product product = new Product();

        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(10);

        when(productRepository.searchProductsByName("Laptop"))
                .thenReturn(List.of(product));

        List<ProductResponse> result =
                productService.searchProducts("Laptop");

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());

        verify(productRepository).searchProductsByName("Laptop");
    }
    @Test
    void testGetAvailableProducts() {

        Product product = new Product();

        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(10);

        when(productRepository.findAvailableProducts())
                .thenReturn(List.of(product));

        List<ProductResponse> result =
                productService.getAvailableProducts();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());

        verify(productRepository).findAvailableProducts();
    }
    @Test
    void testDeleteProduct() {

        Product product = new Product();

        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository).findById(1L);
        verify(productRepository).delete(product);
    }
    @Test
    void testDeleteProductNotFound() {

        when(productRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.deleteProduct(100L)
        );

        verify(productRepository, never()).delete(any(Product.class));
    }
    @Test
    void testGetProductsPagination() {

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("name").ascending()
        );

        Page<Product> productPage =
                new PageImpl<>(List.of());

        when(productRepository.findAll(pageable))
                .thenReturn(productPage);

        Page<ProductResponse> result =
                productService.getProducts(0, 5, "name", "asc");

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(productRepository).findAll(pageable);
    }

    @Test
    void testReduceStock() {

        Product product = new Product();

        product.setName("Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(10);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.reduceStock(1L, 3);

        assertEquals(7, product.getQuantity());

        verify(productRepository).findById(1L);
    }

    @Test
    void testReduceStockInsufficientQuantity() {

        Product product = new Product();

        product.setName("Laptop");
        product.setPrice(new BigDecimal("50000"));
        product.setQuantity(2);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(
                IllegalArgumentException.class,
                () -> productService.reduceStock(1L, 5)
        );

        assertEquals(2, product.getQuantity());
    }
    @Test
    void testReduceStockProductNotFound() {

        when(productRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.reduceStock(100L, 2)
        );
    }
}