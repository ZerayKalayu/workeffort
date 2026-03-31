package com.malam.workeffort.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fixed_assets")
public class FixedAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fixedAssetId;

    @ManyToOne
    @JoinColumn(name = "fixed_asset_type_id")
    private FixedAssetType fixedAssetType;

    @Column(nullable = false)
    private String name;
    private String party;
    private String roleType;
    private String uom;
    private LocalDate lastServicedDate;
    private LocalDate nextServiceDate;

    private BigDecimal productionCapacity;

    // getters/setters
}
