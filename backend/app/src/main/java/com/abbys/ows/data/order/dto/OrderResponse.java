package com.abbys.ows.data.order.dto;

import com.abbys.ows.data.order.OrderStatus;
import com.abbys.ows.data.orderItem.dto.OrderItemResponse;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponse {
    private Long id;
    private String customerName;
    private OrderStatus status;
    private Double total;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private List<OrderItemResponse> items;
}
