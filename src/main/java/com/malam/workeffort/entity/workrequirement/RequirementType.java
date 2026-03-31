package com.malam.workeffort.entity.workrequirement;


import jakarta.persistence.*;

@Entity
@Table(name = "requirement_types")
public class RequirementType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requirementTypeId;

    @Column(nullable = false, length = 255,unique = true)
    private String description;

    // Constructors
    public RequirementType() {
    }

    public RequirementType(Long requirementTypeId, String description) {
        this.requirementTypeId = requirementTypeId;
        this.description = description;
    }

    // Getters and Setters
    public Long getRequirementTypeId() {
        return requirementTypeId;
    }

    public void setRequirementTypeId(Long requirementTypeId) {
        this.requirementTypeId = requirementTypeId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "RequirementType{" +
                "requirementTypeId=" + requirementTypeId +
                ", description='" + description + '\'' +
                '}';
    }
}
