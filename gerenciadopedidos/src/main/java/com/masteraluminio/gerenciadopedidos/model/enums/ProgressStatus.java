package com.masteraluminio.gerenciadopedidos.model.enums;

public enum ProgressStatus {
    PENDING(1),
    IN_PROGRESS(2),
    DELIVERED(3),
    CANCELED(4);

    private int identity;
    ProgressStatus(Integer identity){
        this.identity = identity;
    }

    public static ProgressStatus getStatus(Integer number){
        for(ProgressStatus status : ProgressStatus.values()){
            if(status.identity == number){
                return status;
            }
        }
        throw new RuntimeException("status não encontrado");
    }
}
