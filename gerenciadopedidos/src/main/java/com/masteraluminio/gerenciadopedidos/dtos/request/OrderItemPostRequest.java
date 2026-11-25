package com.masteraluminio.gerenciadopedidos.dtos.request;

import java.util.Objects;

public class OrderItemPostRequest {

    private Long idOrder;
    private Long idProduct;
    private String nameProduct;
    private Integer quantity;

    public OrderItemPostRequest(Long idOrder, Long idProduct, String nameProduct,Integer quantity) {
        this.idOrder = idOrder;
        this.idProduct = idProduct;
        this.nameProduct = nameProduct;
        this.quantity = quantity;
    }

    public Long getIdOrder() {
        return idOrder;
    }

    public Long getIdProduct() {
        return idProduct;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderItemPostRequest that = (OrderItemPostRequest) o;
        return Objects.equals(idOrder, that.idOrder) && Objects.equals(idProduct, that.idProduct) && Objects.equals(quantity, that.quantity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOrder, idProduct, quantity);
    }
}
