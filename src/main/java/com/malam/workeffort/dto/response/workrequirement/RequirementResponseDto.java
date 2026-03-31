package com.malam.workeffort.dto.response.workrequirement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RequirementResponseDto {
    private Long requirementId;
    private String description;
    private LocalDateTime creationDate;
    private BigDecimal quantity;
    private String reason;
    private Long requirementTypeId;
    private String requirementType;

    public RequirementResponseDto() {
    }

    public RequirementResponseDto(Long requirementId, String description, LocalDateTime creationDate, BigDecimal quantity, String reason, String requirementType) {
        this.requirementId = requirementId;
        this.description = description;
        this.creationDate = creationDate;
        this.quantity = quantity;
        this.reason = reason;
        this.requirementType = requirementType;
    }

    // getters & setters


    public Long getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(Long requirementId) {
        this.requirementId = requirementId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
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

    public String getRequirementType() {
        return requirementType;
    }

    public void setRequirementType(String requirementType) {
        this.requirementType = requirementType;
    }

    public Long getRequirementTypeId() {
        return requirementTypeId;
    }

    public void setRequirementTypeId(Long requirementTypeId) {
        this.requirementTypeId = requirementTypeId;
    }

    @Override
    public String toString() {
        return "RequirementResponseDto{" +
                "requirementId=" + requirementId +
                ", description='" + description + '\'' +
                ", creationDate=" + creationDate +
                ", quantity=" + quantity +
                ", reason='" + reason + '\'' +
                ", requirementTypeId=" + requirementTypeId +
                ", requirementType='" + requirementType + '\'' +
                '}';
    }
}