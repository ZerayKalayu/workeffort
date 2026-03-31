package com.malam.workeffort.service.workrequirement;


import com.malam.workeffort.dto.request.workrequirement.DeliverableRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableResponseDto;

import java.util.List;

public interface DeliverableService {

    DeliverableResponseDto create(DeliverableRequestDto dto);

    DeliverableResponseDto getById(Long id);

    List<DeliverableResponseDto> getAll();

    DeliverableResponseDto update(Long id, DeliverableRequestDto dto);

    void delete(Long id);
}