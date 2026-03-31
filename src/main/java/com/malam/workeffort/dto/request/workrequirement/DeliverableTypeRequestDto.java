package com.malam.workeffort.dto.request.workrequirement;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DeliverableTypeRequestDto {
    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

    public DeliverableTypeRequestDto() {
    }


    public DeliverableTypeRequestDto(String description) {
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
        return "DeliverableTypeRequestDto{" +
                "description='" + description + '\'' +
                '}';
    }
}
