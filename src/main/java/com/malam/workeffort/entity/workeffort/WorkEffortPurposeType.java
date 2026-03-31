package com.malam.workeffort.entity.workeffort;

import jakarta.persistence.*;

@Entity
@Table(name = "work_effort_purpose_types")
public class WorkEffortPurposeType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String description;

    public WorkEffortPurposeType() {
    }

    public WorkEffortPurposeType(Long id, String description) {
        this.id = id;
        this.description = description;
    }

    // getters/setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "WorkEffortPurposeType{" +
                "id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}