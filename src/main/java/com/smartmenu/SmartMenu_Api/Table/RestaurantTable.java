package com.smartmenu.SmartMenu_Api.Table;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "tables")
public class RestaurantTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String identification;

    @JsonProperty("table_number")
    private Integer tableNumber;

    @JsonProperty("qr_code_hash")
    @Column(name = "qr_code_hash")
    private String qrCodeHash;

    private Boolean available = true;
}
