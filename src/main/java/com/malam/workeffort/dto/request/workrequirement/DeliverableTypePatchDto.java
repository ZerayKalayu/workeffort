package com.malam.workeffort.dto.request.workrequirement;

public class DeliverableTypePatchDto {
    private String description;

    public DeliverableTypePatchDto() {
    }

    public DeliverableTypePatchDto(String description) {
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
        return "DeliverableTypePatchDto{" +
                "description='" + description + '\'' +
                '}';
    }
}
