package com.malam.workeffort.mapper.workrequirement;


import com.malam.workeffort.dto.request.workrequirement.DeliverableTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableTypeResponseDto;
import com.malam.workeffort.entity.workrequirement.DeliverableType;

public class DeliverableTypeMapper {
    public static DeliverableType toEntity(DeliverableTypeRequestDto dto) {
        DeliverableType entity = new DeliverableType();
        entity.setDescription(dto.getDescription());
        return entity;
    }

    public static DeliverableTypeResponseDto toDto(DeliverableType entity) {
        DeliverableTypeResponseDto dto = new DeliverableTypeResponseDto();
        dto.setId(entity.getDeliverableTypeId());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
