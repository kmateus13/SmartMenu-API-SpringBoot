package com.smartmenu.SmartMenu_Api.Order;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.smartmenu.SmartMenu_Api.Product.Product;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;



    @JsonProperty("product_id")
    public Long getProductId() {
        return product != null ? product.getId() : null;
    }

    @JsonProperty("order_id")
    public Long getOrderId() {
        return order != null ? order.getId() : null;
    }
}
