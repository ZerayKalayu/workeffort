package com.malam.workeffort.dto.request.workrequirement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RequirementRequestDto {
    private Long requirementTypeId;
    private String requirementType;
    private String description;
    private BigDecimal quantity;
    private String reason;
    private LocalDateTime creationDate;

    public RequirementRequestDto() {
    }

    public RequirementRequestDto(String requirementType, String description, BigDecimal quantity, String reason, LocalDateTime creationDate) {
        this.requirementType = requirementType;
        this.description = description;
        this.quantity = quantity;
        this.reason = reason;
        this.creationDate = creationDate;
    }


    // getters & setters

    public Long getRequirementTypeId() {
        return requirementTypeId;
    }

    public void setRequirementTypeId(Long requirementTypeId) {
        this.requirementTypeId = requirementTypeId;
    }

    public String getRequirementType() {
        return requirementType;
    }

    public void setRequirementType(String requirementType) {
        this.requirementType = requirementType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public String toString() {
        return "RequirementRequestDto{" +
                "requirementTypeId=" + requirementTypeId +
                ", requirementType='" + requirementType + '\'' +
                ", description='" + description + '\'' +
                ", quantity=" + quantity +
                ", reason='" + reason + '\'' +
                ", creationDate=" + creationDate +
                '}';
    }
}