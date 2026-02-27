package com.smartmenu.SmartMenu_Api.Order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class OrderItemRequest {
    @JsonProperty("product_id")
    private Long productId;

    private Integer quantity;
}
