package com.smartmenu.SmartMenu_Api.Product;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.smartmenu.SmartMenu_Api.Category.Category;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    private BigDecimal price;

    @JsonProperty("image_URL")
    @Column(name = "image_URL")
    private String imageUrl;

    private Boolean available = true;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @JsonProperty("category_id")
    public Long getCategoryId() {
        return category != null ? category.getId() : null;
    }
}
