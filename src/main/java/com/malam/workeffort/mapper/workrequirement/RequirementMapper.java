package com.malam.workeffort.mapper.workrequirement;


import com.malam.workeffort.dto.request.workrequirement.RequirementRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementResponseDto;
import com.malam.workeffort.entity.workrequirement.Requirement;
import com.malam.workeffort.entity.workrequirement.RequirementType;

public class RequirementMapper {

    // Entity → DTO
    public static RequirementResponseDto toDto(Requirement entity) {

        RequirementResponseDto dto = new RequirementResponseDto();

        dto.setRequirementId(entity.getRequirementId());
        dto.setDescription(entity.getDescription());
        dto.setCreationDate(entity.getCreationDate());
        dto.setQuantity(entity.getQuantity());
        dto.setReason(entity.getReason());

        if (entity.getRequirementType() != null) {
            dto.setRequirementTypeId(entity.getRequirementType().getRequirementTypeId());
            dto.setRequirementType(entity.getRequirementType().getDescription());
        }

        return dto;
    }

    // DTO → Entity
    public static Requirement toEntity(RequirementRequestDto dto, RequirementType type) {

        Requirement entity = new Requirement();

        entity.setDescription(dto.getDescription());
        entity.setCreationDate(dto.getCreationDate());
        entity.setQuantity(dto.getQuantity());
        entity.setReason(dto.getReason());
        entity.setRequirementType(type);

        return entity;
    }
}