package com.malam.workeffort.entity.workrequirement;


import jakarta.persistence.*;

@Entity
@Table(name = "deliverables")
public class Deliverable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deliverable_id")
    private Long deliverableId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "deliverable_type_id")
    private DeliverableType deliverableType;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 500)
    private String description;

    // Constructors
    public Deliverable() {}

    public Deliverable(DeliverableType deliverableType, String name, String description) {
        this.deliverableType = deliverableType;
        this.name = name;
        this.description = description;
    }

    // Getters & Setters
    public Long getDeliverableId() {
        return deliverableId;
    }

    public void setDeliverableId(Long deliverableId) {
        this.deliverableId = deliverableId;
    }

    public DeliverableType getDeliverableType() {
        return deliverableType;
    }

    public void setDeliverableType(DeliverableType deliverableType) {
        this.deliverableType = deliverableType;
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

    @Override
    public String toString() {
        return "Deliverable{" +
                "deliverableId=" + deliverableId +
                ", deliverableType=" + deliverableType +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}