package com.masteraluminio.gerenciadopedidos.dtos.response;

public class ProgressStatusResponse {

    private Long statusTotOrder;

    public ProgressStatusResponse() {
    }

    public ProgressStatusResponse(Long statusTotOrder) {
        this.statusTotOrder = statusTotOrder;
    }

    public Long getStatusTotOrder() {
        return statusTotOrder;
    }

    public void setStatusTotOrder(Long statusTotOrder) {
        this.statusTotOrder = statusTotOrder;
    }
}
