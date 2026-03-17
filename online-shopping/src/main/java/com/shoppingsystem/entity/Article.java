package com.shoppingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "articles")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "LONGTEXT")
    private String content;
    
    @Enumerated(EnumType.STRING)
    private ArticleType type;
    
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Boolean published = false;
    
    public enum ArticleType {
        NOTICE, HELP_DOC, BLOG, PRODUCT_GUIDE
    }
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}