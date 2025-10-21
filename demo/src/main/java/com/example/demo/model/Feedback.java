package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedback")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;       // 顾客用户名
    private String content;        // 留言内容
    private LocalDateTime createdAt; // 留言时间

    // 无参构造
    public Feedback() {
        this.createdAt = LocalDateTime.now(); // 创建对象时自动记录时间
    }

    // 全参构造
    public Feedback(String username, String content) {
        this.username = username;
        this.content = content;
        this.createdAt = LocalDateTime.now(); // 创建对象时自动记录时间
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
