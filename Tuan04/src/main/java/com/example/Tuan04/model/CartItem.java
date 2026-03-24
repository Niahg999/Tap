package com.example.Tuan04.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem implements java.io.Serializable {
    private int productId;
    private String name;
    private long price;
    private int quantity;
}
