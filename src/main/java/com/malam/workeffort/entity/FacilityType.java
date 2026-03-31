package com.malam.workeffort.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "facility_types")
public class FacilityType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "facility_type_id")
    private Long facilityTypeId;

    @Column(nullable = false, length = 255, unique = true)
    private String description;

    // Constructors
    public FacilityType() {}

    public FacilityType(String description) {
        this.description = description;
    }

    // Getters & Setters
    public Long getFacilityTypeId() {
        return facilityTypeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "FacilityType{" +
                "facilityTypeId=" + facilityTypeId +
                ", description='" + description + '\'' +
                '}';
    }
}