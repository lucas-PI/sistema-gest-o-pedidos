package com.masteraluminio.gerenciadopedidos.dtos.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.masteraluminio.gerenciadopedidos.dtos.request.OrderItemPostRequest;
import com.masteraluminio.gerenciadopedidos.model.Order;
import com.masteraluminio.gerenciadopedidos.model.OrderItem;
import com.masteraluminio.gerenciadopedidos.model.enums.StatusPriority;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class OrderDTO {

    private Long id;
    private String description;
    private Integer quantity;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private StatusPriority statusPriority;
    private String observation;
    private String progressStatus;
    private Long idUser;
    private String nameUser;
    @JsonProperty("items")
    private Set<OrderItemPostRequest> orderItemPostRequestSet = new HashSet<>();

    public OrderDTO() {
    }

    public OrderDTO(Long id, String description, Integer quantity,
                    String statusPriority, String observation, String progressStatus, Long idUser, Set<OrderItemPostRequest> orderItemPostRequest) {
        this.id = id;
        this.description = description;
        this.quantity = quantity;
        this.statusPriority = StatusPriority.valueOf(statusPriority.toUpperCase(Locale.ROOT).trim());
        this.observation = observation;
        this.progressStatus = progressStatus;
        this.idUser = idUser;
        this.orderItemPostRequestSet = orderItemPostRequest;
    }

    public OrderDTO(Order order) {
        this.id = order.getId();
        this.description = order.getDescription();
        this.quantity = order.getQuantity();
        this.createdAt = order.getCreatedAt();
        this.updatedAt = order.getUpdatedAt();
        statusPriority = order.getStatusPriority();
        this.observation = order.getObservation();
        this.progressStatus = order.getProgressStatus().toString();
        idUser = order.getUser().getId();
        this.nameUser = order.getUser().getName();
        for (OrderItem oi : order.getItems()){
            orderItemPostRequestSet.add(new OrderItemPostRequest(oi.getOrder().getId(), oi.getProduct().getId(),oi.getProduct().getName(),oi.getQuantity()));
        }
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public StatusPriority getStatusPriority() {
        return statusPriority;
    }

    public String getObservation() {
        return observation;
    }

    public String getProgressStatus() {
        return progressStatus;
    }

    public Long getIdUser() {
        return idUser;
    }

    public String getNameUser() {
        return nameUser;
    }

    public Set<OrderItemPostRequest> getOrderItemPostRequestSet() {
        return orderItemPostRequestSet;
    }
}
