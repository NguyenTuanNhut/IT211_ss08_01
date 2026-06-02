package com.bai1.repository;

import com.bai1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Transactional
    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity + :qty
            where p.sku = :sku
            """)
    int stockIn(String sku, Integer qty);

    @Transactional
    @Modifying
    @Query("""
            update Product p
            set p.quantity = p.quantity - :qty
            where p.sku = :sku
            and p.quantity >= :qty
            """)
    int stockOut(String sku, Integer qty);
}