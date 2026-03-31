package com.malam.workeffort.service.workrequirement;



import com.malam.workeffort.dto.request.workrequirement.DeliverableTypePatchDto;
import com.malam.workeffort.dto.request.workrequirement.DeliverableTypeRequestDto;
import com.malam.workeffort.dto.response.workrequirement.DeliverableTypeResponseDto;

import java.util.List;

public interface DeliverableTypeService {
    DeliverableTypeResponseDto create(DeliverableTypeRequestDto request);

    List<DeliverableTypeResponseDto> getAll();

    DeliverableTypeResponseDto getById(Long id);

    DeliverableTypeResponseDto update(Long id, DeliverableTypeRequestDto deliverableType);

    DeliverableTypeResponseDto patch(Long id, DeliverableTypePatchDto patchDto);

    void delete(Long id);
}
