package com.malam.workeffort.dto.request.workrequirement;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RequirementTypeRequestDto {
    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

    public RequirementTypeRequestDto() {
    }

    public RequirementTypeRequestDto(String description) {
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
        return "RequirementTypeRequestDto{" +
                "description='" + description + '\'' +
                '}';
    }
}
