package com.masteraluminio.gerenciadopedidos.services;

import com.masteraluminio.gerenciadopedidos.dtos.request.OrderItemPostRequest;
import com.masteraluminio.gerenciadopedidos.model.Order;
import com.masteraluminio.gerenciadopedidos.model.OrderItem;
import com.masteraluminio.gerenciadopedidos.model.OrderItemPK;
import com.masteraluminio.gerenciadopedidos.model.Product;
import com.masteraluminio.gerenciadopedidos.repositories.OrderItemRepository;
import com.masteraluminio.gerenciadopedidos.repositories.OrderRepository;
import com.masteraluminio.gerenciadopedidos.repositories.ProductRepository;
import com.masteraluminio.gerenciadopedidos.services.excptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OrderItemService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderRepository orderRepository, ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }
    @Transactional
    public OrderItem addOrderItem(OrderItemPostRequest orderItemPostRequest){

        Product product = productRepository.findById(orderItemPostRequest.getIdProduct())
                .orElseThrow(() -> new ResourceNotFoundException(orderItemPostRequest.getIdProduct()));

        Order order = orderRepository.findById(orderItemPostRequest.getIdOrder()).
                orElseThrow(() -> new ResourceNotFoundException(orderItemPostRequest.getIdOrder()));

        OrderItem orderItem = new OrderItem(order, product, orderItemPostRequest.getQuantity(),null);
        return orderItemRepository.save(orderItem);
    }

    @Transactional
    public OrderItem addOrderItem(OrderItemPostRequest orderItemPostRequest, Order order){

        Product product = productRepository.findById(orderItemPostRequest.getIdProduct())
                .orElseThrow(() -> new ResourceNotFoundException(orderItemPostRequest.getIdProduct()));

        OrderItem orderItem = new OrderItem(order, product, orderItemPostRequest.getQuantity(),null);
        return orderItemRepository.save(orderItem);
    }

    @Transactional
    public OrderItem updateOrderItem(OrderItemPostRequest orderItemPostRequest,Order order){

        Product product = productRepository.findById(orderItemPostRequest.getIdProduct())
                .orElseThrow(() -> new ResourceNotFoundException(orderItemPostRequest.getIdProduct()));

        OrderItemPK idOrderItem =  new OrderItemPK(order, product);
        if(orderItemRepository.findById(idOrderItem).isPresent()) {
            OrderItem orderItem = orderItemRepository.findById(idOrderItem).get();

            Optional.ofNullable(orderItemPostRequest.getQuantity()).ifPresent(quant -> orderItem.setQuantity(quant));
            return orderItemRepository.save(orderItem);
        }else {
            return addOrderItem(orderItemPostRequest);
        }
    }
}
