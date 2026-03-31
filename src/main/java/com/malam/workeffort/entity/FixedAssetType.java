package com.malam.workeffort.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fixed_asset_types")
public class FixedAssetType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String description;

    public FixedAssetType() {
    }

    public FixedAssetType(Long id, String description) {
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
        return "FixedAssetType{" +
                "id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}