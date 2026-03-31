package com.malam.workeffort.mapper.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.RequirementTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementTypeResponseDto;
import com.malam.workeffort.entity.workrequirement.RequirementType;

public class RequirementTypeMapper {

    public static RequirementType toEntity(RequirementTypeRequestDto dto) {
        RequirementType entity = new RequirementType();
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public static RequirementTypeResponseDto toDto(RequirementType entity) {
        RequirementTypeResponseDto dto = new RequirementTypeResponseDto();
        dto.setId(entity.getRequirementTypeId());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}