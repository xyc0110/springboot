package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // 菜名
    private String description; // 描述
    private double price;       // 价格
    private String restaurant;  // 所属餐厅（用户名）
    private String imageUrl;    // 图片 URL

    private String category;    // 分类（如：五道、主食、饮品）
    private String flavor;      // 口味（如：辣、甜、清淡）
    private String ingredient;  // 主要食材

    // 无参构造
    public Menu() {}

    // 全参构造
    public Menu(String name, String description, double price, String restaurant,
                String imageUrl, String category, String flavor, String ingredient) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.restaurant = restaurant;
        this.imageUrl = imageUrl;
        this.category = category;
        this.flavor = flavor;
        this.ingredient = ingredient;
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getRestaurant() { return restaurant; }
    public void setRestaurant(String restaurant) { this.restaurant = restaurant; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFlavor() { return flavor; }
    public void setFlavor(String flavor) { this.flavor = flavor; }

    public String getIngredient() { return ingredient; }
    public void setIngredient(String ingredient) { this.ingredient = ingredient; }
}
