package com.shoppingsystem.repository;

import com.shoppingsystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // 根据分类查找商品
    List<Product> findByCategory(String category);
    
    // 根据名称模糊搜索
    List<Product> findByNameContainingIgnoreCase(String name);
    
    // 查找价格范围内的商品
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);
    
    // 按价格排序
    List<Product> findAllByOrderByPriceAsc();
    List<Product> findAllByOrderByPriceDesc();
    
    // 查找库存大于0的商品
    List<Product> findByStockGreaterThan(Integer stock);
}