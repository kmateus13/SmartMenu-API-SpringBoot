package com.smartmenu.SmartMenu_Api.Order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class OrderUpdateStatusRequest {

    @JsonProperty("ids")
    private List<Long> ids;

    @JsonProperty("status")
    private OrderStatus status;
}
