package com.malam.workeffort.entity.workrequirement;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "requirements")
public class Requirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "requirement_id")
    private Long requirementId;

    @Column(nullable = false, length = 255)
    private String description;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Column(precision = 15, scale = 2)
    private BigDecimal quantity;

    @Column(length = 500)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "requirement_type_id")
    private RequirementType requirementType;

    // 🔹 Constructors
    public Requirement() {}

    public Requirement(String description, LocalDateTime creationDate,
                       BigDecimal quantity, String reason) {
        this.description = description;
        this.creationDate = creationDate;
        this.quantity = quantity;
        this.reason = reason;
    }

    // 🔹 Getters and Setters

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

    public RequirementType getRequirementType() {
        return requirementType;
    }

    public void setRequirementType(RequirementType requirementType) {
        this.requirementType = requirementType;
    }

    @PrePersist
    public void prePersist() {
        this.creationDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Requirement{" +
                "requirementId=" + requirementId +
                ", description='" + description + '\'' +
                ", creationDate=" + creationDate +
                ", quantity=" + quantity +
                ", reason='" + reason + '\'' +
                '}';
    }
}