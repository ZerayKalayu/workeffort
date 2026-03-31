package com.malam.workeffort.dto.response.workrequirement;

import java.time.LocalDate;

public class DeliverableResponseDto {
    private Long deliverableId;
    private String name;
    private String description;
    private LocalDate creationDate;
    private Integer quantity;
    private String status;

    private Long deliverableTypeId;
    private String deliverableType;

    public DeliverableResponseDto() {
    }

    public Long getDeliverableId() {
        return deliverableId;
    }

    public void setDeliverableId(Long deliverableId) {
        this.deliverableId = deliverableId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getDeliverableTypeId() {
        return deliverableTypeId;
    }

    public void setDeliverableTypeId(Long deliverableTypeId) {
        this.deliverableTypeId = deliverableTypeId;
    }

    public String getDeliverableType() {
        return deliverableType;
    }

    public void setDeliverableType(String deliverableType) {
        this.deliverableType = deliverableType;
    }

    @Override
    public String toString() {
        return "DeliverableResponseDto{" +
                "deliverableId=" + deliverableId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", creationDate=" + creationDate +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                ", deliverableTypeId=" + deliverableTypeId +
                ", deliverableType='" + deliverableType + '\'' +
                '}';
    }
}