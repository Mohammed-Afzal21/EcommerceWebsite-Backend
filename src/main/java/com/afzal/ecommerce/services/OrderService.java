package com.afzal.ecommerce.services;

import com.afzal.ecommerce.dto.OrderRequest;
import com.afzal.ecommerce.dto.OrderResponse;
import com.afzal.ecommerce.entity.*;
import com.afzal.ecommerce.exception.ResourceNotFoundException;
import com.afzal.ecommerce.repository.CustomerRepository;
import com.afzal.ecommerce.repository.OrderRepository;
import com.afzal.ecommerce.repository.ProductRepository;
import com.afzal.ecommerce.entity.OrderStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(CustomerRepository customerRepository,
                        ProductRepository productRepository,
                        OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderRequest.OrderItemRequest itemRequest : request.getItems()) {

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Product not found"));

            int quantity = itemRequest.getQuantity();

            if (product.getQuantity() < quantity) {
                throw new IllegalArgumentException(
                        "Insufficient stock for " + product.getName());
            }

            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(quantity));

            totalAmount = totalAmount.add(itemTotal);

            product.setQuantity(product.getQuantity() - quantity);

            OrderItem orderItem = new OrderItem(
                    order,
                    product,
                    quantity,
                    product.getPrice()
            );

            order.addOrderItem(orderItem);
        }

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        List<OrderResponse.OrderItemResponse> responseItems =
                new ArrayList<>();

        for (OrderItem item : savedOrder.getOrderItems()) {
            responseItems.add(
                    new OrderResponse.OrderItemResponse(
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.getPrice()
                    )
            );
        }

        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getTotalAmount(),
                customer.getName(),
                responseItems,
                savedOrder.getStatus().name()
        );
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAllOrderDetails()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findOrderDetailsById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        return mapToResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByCustomer(Long customerId) {

        return orderRepository.findOrderDetailsByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private OrderResponse mapToResponse(Order order) {

        List<OrderResponse.OrderItemResponse> items =
                order.getOrderItems()
                        .stream()
                        .map(item -> new OrderResponse.OrderItemResponse(
                                item.getProduct().getName(),
                                item.getQuantity(),
                                item.getPrice()
                        ))
                        .toList();

        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getCustomer().getName(),
                items,
                order.getStatus().name()
        );
    }

    @Transactional
    public OrderResponse cancelOrder(Long orderId) {

        Order order = orderRepository.findOrderDetailsById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new IllegalArgumentException(
                    "Order has already been cancelled");
        }

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only pending orders can be cancelled");
        }

        for (OrderItem item : order.getOrderItems()) {

            Product product = item.getProduct();

            product.setQuantity(
                    product.getQuantity() + item.getQuantity());
        }

        order.setStatus(OrderStatus.CANCELLED);

        return mapToResponse(order);
    }
}