package com.malam.workeffort.dto.request.workrequirement;

public class RequirementTypePatchDto {
    private String description;

    public RequirementTypePatchDto() {
    }

    public RequirementTypePatchDto(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "RequirementTypePatchDto{" +
                "description='" + description + '\'' +
                '}';
    }
}
