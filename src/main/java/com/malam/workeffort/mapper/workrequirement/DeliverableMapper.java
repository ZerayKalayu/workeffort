package com.malam.workeffort.mapper.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.DeliverableRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableResponseDto;
import com.malam.workeffort.entity.workrequirement.Deliverable;
import com.malam.workeffort.entity.workrequirement.DeliverableType;

public class DeliverableMapper {

    // Entity → DTO
    public static DeliverableResponseDto toDto(Deliverable entity) {

        DeliverableResponseDto dto = new DeliverableResponseDto();

        dto.setDeliverableId(entity.getDeliverableId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());

        if (entity.getDeliverableType() != null) {
            dto.setDeliverableTypeId(entity.getDeliverableType().getDeliverableTypeId());
            dto.setDeliverableType(entity.getDeliverableType().getDescription());
        }

        return dto;
    }

    // DTO → Entity
    public static Deliverable toEntity(DeliverableRequestDto dto, DeliverableType type) {

        Deliverable entity = new Deliverable();

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setDeliverableType(type);

        return entity;
    }
}
