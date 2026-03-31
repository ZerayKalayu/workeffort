package com.malam.workeffort.entity.workrequirement;

import jakarta.persistence.*;

@Entity
@Table(
        name = "deliverable_types",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_deliverable_type_description",
                        columnNames = "description"
                )
        }
)
public class DeliverableType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deliverable_type_id")
    private Long deliverableTypeId;

    @Column(nullable = false, length = 255)
    private String description;

    // Constructors
    public DeliverableType() {}

    public DeliverableType(String description) {
        this.description = description;
    }

    // Getters & Setters
    public Long getDeliverableTypeId() {
        return deliverableTypeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "DeliverableType{" +
                "deliverableTypeId=" + deliverableTypeId +
                ", description='" + description + '\'' +
                '}';
    }
}