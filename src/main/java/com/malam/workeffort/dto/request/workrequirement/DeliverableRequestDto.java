package com.malam.workeffort.dto.request.workrequirement;

import java.time.LocalDate;

public class DeliverableRequestDto {
    private String name;
    private String description;
    private LocalDate creationDate;
    private Integer quantity;
    private String status;

    private Long deliverableTypeId;

    public DeliverableRequestDto() {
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

    @Override
    public String toString() {
        return "DeliverableRequestDto{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", creationDate=" + creationDate +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                ", deliverableTypeId=" + deliverableTypeId +
                '}';
    }
}