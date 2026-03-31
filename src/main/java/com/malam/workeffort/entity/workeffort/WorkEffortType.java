package com.malam.workeffort.entity.workeffort;

import jakarta.persistence.*;

@Entity
@Table(name = "work_effort_types")
public class WorkEffortType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
}