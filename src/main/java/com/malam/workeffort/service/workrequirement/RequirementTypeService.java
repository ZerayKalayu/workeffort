package com.malam.workeffort.service.workrequirement;

import com.malam.workeffort.dto.request.workrequirement.RequirementTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.RequirementTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementTypeResponseDto;

import java.util.List;

public interface RequirementTypeService {
    RequirementTypeResponseDto create(RequirementTypeRequestDto request);

    List<RequirementTypeResponseDto> getAll();

    RequirementTypeResponseDto getById(Long id);

    RequirementTypeResponseDto update(Long id, RequirementTypeRequestDto requirementType);

    RequirementTypeResponseDto patch(Long id, RequirementTypePatchDto patchDto);

    void delete(Long id);
}

