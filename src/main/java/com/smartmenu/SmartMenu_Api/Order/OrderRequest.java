package com.smartmenu.SmartMenu_Api.Order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    @JsonProperty("table_id")
    private Long tableId;

    @JsonProperty("orderItems")
    private List<OrderItemRequest> items;
}
