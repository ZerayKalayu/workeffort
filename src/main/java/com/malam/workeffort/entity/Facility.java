package com.malam.workeffort.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "facilities")
public class Facility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "facility_id")
    private Long facilityId;

    @ManyToOne
    @JoinColumn(name = "facility_type_id", nullable = false)
    private FacilityType facilityType;

    @Column(name = "square_footage", precision = 15, scale = 2)
    private BigDecimal squareFootage;

    @Column(length = 500)
    private String description;

    @Column(name = "facility_name", nullable = false, length = 255)
    private String facilityName;

    // Constructors
    public Facility() {}

    public Facility(FacilityType facilityType, BigDecimal squareFootage,
                    String description, String facilityName) {
        this.facilityType = facilityType;
        this.squareFootage = squareFootage;
        this.description = description;
        this.facilityName = facilityName;
    }

    // Getters & Setters
    public Long getFacilityId() {
        return facilityId;
    }

    public FacilityType getFacilityType() {
        return facilityType;
    }

    public void setFacilityType(FacilityType facilityType) {
        this.facilityType = facilityType;
    }

    public BigDecimal getSquareFootage() {
        return squareFootage;
    }

    public void setSquareFootage(BigDecimal squareFootage) {
        this.squareFootage = squareFootage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    @Override
    public String toString() {
        return "Facility{" +
                "facilityId=" + facilityId +
                ", facilityType=" + facilityType +
                ", squareFootage=" + squareFootage +
                ", description='" + description + '\'' +
                ", facilityName='" + facilityName + '\'' +
                '}';
    }
}