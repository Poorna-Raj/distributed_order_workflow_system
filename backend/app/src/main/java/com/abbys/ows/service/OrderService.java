package com.abbys.ows.service;

import com.abbys.ows.data.order.Order;
import com.abbys.ows.data.order.OrderRepository;
import com.abbys.ows.data.order.OrderStatus;
import com.abbys.ows.data.order.dto.CreateOrderRequest;
import com.abbys.ows.data.order.dto.OrderResponse;
import com.abbys.ows.data.orderItem.OrderItem;
import com.abbys.ows.data.orderItem.dto.OrderItemRequest;
import com.abbys.ows.data.orderItem.dto.OrderItemResponse;
import com.abbys.ows.data.product.Product;
import com.abbys.ows.data.product.ProductRepository;
import com.abbys.ows.exception.InsufficientStockException;
import com.abbys.ows.exception.NotFoundException;
import com.abbys.ows.service.client.EventServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final EventServiceClient eventServiceClient;

    public OrderResponse createOrder(CreateOrderRequest request) {
        log.info("Creating new order for customer:{}", request.getCustomerName());

        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .status(OrderStatus.PENDING)
                .total(0.0)
                .build();

        double total = 0.0;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product p = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new NotFoundException("Product not found with id: " + itemRequest.getProductId()));

            if (!p.hasStock(itemRequest.getQuantity())) {
                throw new InsufficientStockException(
                        String.format("Insufficient stock for product: %s. Available: %d, Requested: %d", p.getName(), p.getStock(), itemRequest.getQuantity())
                );
            }

            p.reduceStock(itemRequest.getQuantity());

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(itemRequest.getQuantity())
                    .price(p.getPrice())
                    .build();

            order.addItem(item);
            total += item.getSubtotal();
        }

        order.setTotal(total);
        Order savedOrder = orderRepository.save(order);
        /* TODO:: There could be a timing issue because the order expiration set to 15 mins after creation so check for proper value */
        eventServiceClient.scheduleExpiration(savedOrder.getId(), 30);

        log.info("Order created successfully with id: {} and total: {}", savedOrder.getId(), total);
        return mapToOrderResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {
        Order order = findOrderById(id);
        return mapToOrderResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByCustomerName(String customerName) {
        return orderRepository.findByCustomerNameContainingIgnoreCase(customerName)
                .stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByStatus(String status) {

        return orderRepository.findByStatus(getOrderStatusFromString(status))
                .stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse updateOrderStatus(Long id, String status) {
        Order order = findOrderById(id);
        OrderStatus newStatus = getOrderStatusFromString(status);
        OrderStatus oldStatus = order.getStatus();

        validateStateTransition(order.getStatus(), newStatus);

        order.setStatus(newStatus);
        Order updatedOrder = orderRepository.save(order);

        log.info("Order {} status updated from {} to {}", id, oldStatus, newStatus);
        return mapToOrderResponse(updatedOrder);
    }

    public OrderResponse cancelOrder(Long id) {
        Order o = findOrderById(id);

        if (o.getStatus() == OrderStatus.COMPLETED) {
            throw new IllegalArgumentException("Cannot cancel a completed order");
        }

        if (o.getStatus() == OrderStatus.CANCELLED) {
            throw new IllegalArgumentException("Order is already cancelled");
        }

        restockOrder(o);

        validateStateTransition(o.getStatus(), OrderStatus.CANCELLED);
        o.setStatus(OrderStatus.CANCELLED);
        Order cancelledOrder = orderRepository.save(o);

        log.info("Order {} cancelled and stock restored", id);
        return mapToOrderResponse(cancelledOrder);
    }

    public void checkOrderExpire(Long id) {
        Order order = findOrderById(id);

        if (order.getStatus() == OrderStatus.PENDING) {
            validateStateTransition(OrderStatus.PENDING, OrderStatus.EXPIRED);
            restockOrder(order);
            order.setStatus(OrderStatus.EXPIRED);
            orderRepository.save(order);
        }
    }

    public void deleteOrder(Long id) {
        Order order = findOrderById(id);

        if (order.getStatus() != OrderStatus.CANCELLED && order.getStatus() != OrderStatus.EXPIRED) {
            throw new IllegalStateException("Only cancelled or expired orders can be deleted. Current status: " + order.getStatus());
        }

        orderRepository.delete(order);
        log.info("Order {} deleted successfully", id);
    }

    private static OrderStatus getOrderStatusFromString(String status) {
        OrderStatus oStatus;
        try {
            oStatus = OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("Invalid value for the Order Status");
        }
        return oStatus;
    }

    private void restockOrder(Order o) {
        for (OrderItem i : o.getItems()) {
            Product p = i.getProduct();
            p.increaseStock(i.getQuantity());
            productRepository.save(p);
        }
    }

    private Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found with id: " + id));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> OrderItemResponse.builder()
                        .id(item.getId())
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .price(item.getPrice())
                        .subtotal(item.getSubtotal())
                        .build())
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .status(order.getStatus())
                .total(order.getTotal())
                .createdAt(order.getCreatedAt())
                .expiresAt(order.getExpiresAt())
                .items(itemResponses)
                .build();
    }

    private void validateStateTransition(OrderStatus current, OrderStatus updated) {
        if (current == OrderStatus.COMPLETED) {
            throw new IllegalArgumentException("Cannot change status of a completed order.");
        }

        if (current == OrderStatus.CANCELLED || current == OrderStatus.EXPIRED) {
            throw new IllegalArgumentException(
                    String.format("Cannot change status of a %s order", current.name().toLowerCase())
            );
        }

        if (current == OrderStatus.PENDING && updated == OrderStatus.PAID) {
            log.debug("Valid transition: PENDING to PAID");
        } else if (current == OrderStatus.PAID && updated == OrderStatus.COMPLETED) {
            log.debug("Valid transition: PAID to COMPLETED");
        } else if (updated == OrderStatus.CANCELLED) {
            log.debug("Valid transition: {} to CANCELLED", current);
        } else if (current == OrderStatus.PENDING && updated == OrderStatus.EXPIRED) {
            log.debug("Valid transition: {} to EXPIRED", current);
        } else {
            throw new IllegalArgumentException(
                    String.format("Invalid status transition from %s to %s", current, updated)
            );
        }
    }
}
