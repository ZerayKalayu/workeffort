package com.malam.workeffort.entity.workrequirement;

import com.malam.workeffort.entity.FixedAsset;
import jakarta.persistence.*;

@Entity(name = "work_requirements")
public class WorkRequirement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requirementId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "requirement_id")
    private Requirement requirement;
    @ManyToOne
    @JoinColumn(name="deliverbale_id")
    private Deliverable deliverable;

    @ManyToOne
    @JoinColumn(name="fixed_assest_id",nullable = false)
    private FixedAsset fixedAsset;

    public WorkRequirement() {
    }

    public WorkRequirement(Long requirementId, Requirement requirement, Deliverable deliverable, FixedAsset fixedAsset) {
        this.requirementId = requirementId;
        this.requirement = requirement;
        this.deliverable = deliverable;
        this.fixedAsset = fixedAsset;
    }

    public Long getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(Long id) {
        this.requirementId = id;
    }

    public Requirement getRequirement() {
        return requirement;
    }

    public void setRequirement(Requirement requirement) {
        this.requirement = requirement;
    }

    public Deliverable getDeliverable() {
        return deliverable;
    }

    public void setDeliverable(Deliverable deliverable) {
        this.deliverable = deliverable;
    }

    public FixedAsset getFixedAsset() {
        return fixedAsset;
    }

    public void setFixedAsset(FixedAsset fixedAsset) {
        this.fixedAsset = fixedAsset;
    }

    @Override
    public String toString() {
        return "WorkRequirement{" +
                "id=" + requirementId +
                ", requirement=" + requirement +
                ", deliverable=" + deliverable +
                ", fixedAsset=" + fixedAsset +
                '}';
    }
}
