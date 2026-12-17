package com.afzal.ecommerce.repository;


import com.afzal.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Long> {


    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findProductsAbovePrice(@Param("price") BigDecimal price);

    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Product> searchProductsByName(@Param("name") String name);

    @Query("SELECT p FROM Product p WHERE p.quantity > 0")
    List<Product> findAvailableProducts();

    @Query(
            value = "SELECT * FROM products WHERE price > :price",
            nativeQuery = true
    )
    List<Product> findProductsAbovePriceNative(
            @Param("price") BigDecimal price
    );
    @Query(
            value = "SELECT * FROM products WHERE quantity = 0",
            nativeQuery = true
    )
    List<Product> findOutOfStockProducts();

    @Query(
            value = "SELECT * FROM products WHERE LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))",
            nativeQuery = true
    )
    List<Product> searchProductsNative(
            @Param("name") String name
    );

    List<Product> findByName(String name);

    List<Product> findByPriceGreaterThan(BigDecimal price);

    List<Product> findByPriceLessThan(BigDecimal price);

    List<Product> findByQuantityGreaterThan(Integer quantity);

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    boolean existsByName(String name);

    long countByQuantityGreaterThan(Integer quantity);
}
