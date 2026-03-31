package com.malam.workeffort.service.workrequirement;


import com.malam.workeffort.dto.request.workrequirement.RequirementRequestDto;
import com.malam.workeffort.dto.response.workrequirement.RequirementResponseDto;

import java.util.List;

public interface RequirementService {
    RequirementResponseDto create(RequirementRequestDto dto);
    RequirementResponseDto getById(Long id);
    List<RequirementResponseDto> getAll();
    RequirementResponseDto update(Long id, RequirementRequestDto dto);
    void delete(Long id);
}