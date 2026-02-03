package com.microservice.shoppingcart.http.response;

import com.microservice.shoppingcart.dto.CartItemDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShoppingCartByUserResponse {

    private Long userId;
    private String userName;
    private List<ProductByCartItemResponse> product = new ArrayList<>();
}
