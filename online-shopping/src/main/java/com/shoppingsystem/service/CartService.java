package com.shoppingsystem.service;

import com.shoppingsystem.entity.CartItem;
import com.shoppingsystem.entity.Product;
import com.shoppingsystem.entity.User;
import com.shoppingsystem.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ProductService productService;
    
    // 添加到购物车
    public CartItem addToCart(User user, Long productId, Integer quantity) {
        // 检查商品是否存在
        Product product = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("商品不存在"));
        
        // 检查库存
        if (product.getStock() < quantity) {
            throw new RuntimeException("库存不足");
        }
        
        // 检查是否已在购物车中
        Optional<CartItem> existingItem = cartItemRepository.findByUserAndProductId(user, productId);
        
        if (existingItem.isPresent()) {
            // 更新数量
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            return cartItemRepository.save(item);
        } else {
            // 新增购物车项
            CartItem newItem = new CartItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            return cartItemRepository.save(newItem);
        }
    }
    
    // 获取用户购物车
    public List<CartItem> getCartItems(User user) {
        return cartItemRepository.findByUser(user);
    }
    
    // 更新购物车项数量
    public CartItem updateQuantity(User user, Long productId, Integer quantity) {
        if (quantity <= 0) {
            removeFromCart(user, productId);
            return null;
        }
        
        CartItem item = cartItemRepository.findByUserAndProductId(user, productId)
                .orElseThrow(() -> new RuntimeException("购物车项不存在"));
        
        // 检查库存
        if (item.getProduct().getStock() < quantity) {
            throw new RuntimeException("库存不足");
        }
        
        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }
    
    // 从购物车移除
    public void removeFromCart(User user, Long productId) {
        cartItemRepository.deleteByUserAndProductId(user, productId);
    }
    
    // 清空购物车
    public void clearCart(User user) {
        cartItemRepository.deleteByUser(user);
    }
    
    // 计算购物车总价
    public Double getCartTotal(User user) {
        List<CartItem> items = getCartItems(user);
        return items.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }
    
    // 获取购物车商品数量
    public int getCartItemCount(User user) {
        return cartItemRepository.countByUser(user);
    }
}