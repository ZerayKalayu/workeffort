package com.malam.workeffort.entity.workeffort;

import com.malam.workeffort.entity.Facility;
import com.malam.workeffort.entity.FixedAsset;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "work_efforts")
public class WorkEffort {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workEffortId;

    // 🔹 Relationships
    @ManyToOne
    private WorkEffortPurposeType purposeType;

    @ManyToOne
    private WorkEffortType type;

    @ManyToOne
    private FixedAsset fixedAsset;

    @ManyToOne
    private Facility facility;

    // 🔹 Basic fields
    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    // 🔹 Scheduling
    private LocalDateTime scheduledStartDate;
    private LocalDateTime scheduledCompletionDate;

    // 🔹 Financials
    private BigDecimal totalBirrAllowed;

    // 🔹 Time planning
    private BigDecimal totalHoursAllowed;
    private BigDecimal estimatedHours;

    // 🔹 Execution
    private String specialTerms;

    private LocalDateTime actualCompletionDate;

    private BigDecimal actualHours;

    public WorkEffort() {
    }

    public WorkEffort(Long workEffortId, WorkEffortPurposeType purposeType, WorkEffortType type, FixedAsset fixedAsset, Facility facility, String name, String description, LocalDateTime scheduledStartDate, LocalDateTime scheduledCompletionDate, BigDecimal totalBirrAllowed, BigDecimal totalHoursAllowed, BigDecimal estimatedHours, String specialTerms, LocalDateTime actualCompletionDate, BigDecimal actualHours) {
        this.workEffortId = workEffortId;
        this.purposeType = purposeType;
        this.type = type;
        this.fixedAsset = fixedAsset;
        this.facility = facility;
        this.name = name;
        this.description = description;
        this.scheduledStartDate = scheduledStartDate;
        this.scheduledCompletionDate = scheduledCompletionDate;
        this.totalBirrAllowed = totalBirrAllowed;
        this.totalHoursAllowed = totalHoursAllowed;
        this.estimatedHours = estimatedHours;
        this.specialTerms = specialTerms;
        this.actualCompletionDate = actualCompletionDate;
        this.actualHours = actualHours;
    }

    // getters/setters


    public Long getWorkEffortId() {
        return workEffortId;
    }

    public void setWorkEffortId(Long workEffortId) {
        this.workEffortId = workEffortId;
    }

    public WorkEffortPurposeType getPurposeType() {
        return purposeType;
    }

    public void setPurposeType(WorkEffortPurposeType purposeType) {
        this.purposeType = purposeType;
    }

    public WorkEffortType getType() {
        return type;
    }

    public void setType(WorkEffortType type) {
        this.type = type;
    }

    public FixedAsset getFixedAsset() {
        return fixedAsset;
    }

    public void setFixedAsset(FixedAsset fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    public Facility getFacility() {
        return facility;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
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

    public LocalDateTime getScheduledStartDate() {
        return scheduledStartDate;
    }

    public void setScheduledStartDate(LocalDateTime scheduledStartDate) {
        this.scheduledStartDate = scheduledStartDate;
    }

    public LocalDateTime getScheduledCompletionDate() {
        return scheduledCompletionDate;
    }

    public void setScheduledCompletionDate(LocalDateTime scheduledCompletionDate) {
        this.scheduledCompletionDate = scheduledCompletionDate;
    }

    public BigDecimal getTotalBirrAllowed() {
        return totalBirrAllowed;
    }

    public void setTotalBirrAllowed(BigDecimal totalBirrAllowed) {
        this.totalBirrAllowed = totalBirrAllowed;
    }

    public BigDecimal getTotalHoursAllowed() {
        return totalHoursAllowed;
    }

    public void setTotalHoursAllowed(BigDecimal totalHoursAllowed) {
        this.totalHoursAllowed = totalHoursAllowed;
    }

    public BigDecimal getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(BigDecimal estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public String getSpecialTerms() {
        return specialTerms;
    }

    public void setSpecialTerms(String specialTerms) {
        this.specialTerms = specialTerms;
    }

    public LocalDateTime getActualCompletionDate() {
        return actualCompletionDate;
    }

    public void setActualCompletionDate(LocalDateTime actualCompletionDate) {
        this.actualCompletionDate = actualCompletionDate;
    }

    public BigDecimal getActualHours() {
        return actualHours;
    }

    public void setActualHours(BigDecimal actualHours) {
        this.actualHours = actualHours;
    }


}