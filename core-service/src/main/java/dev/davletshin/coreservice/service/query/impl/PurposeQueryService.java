package dev.davletshin.coreservice.service.query.impl;

import dev.davletshin.coreservice.domain.model.Purpose;
import dev.davletshin.coreservice.repository.PurposeRepository;
import dev.davletshin.coreservice.service.query.GetListPageable;
import dev.davletshin.coreservice.service.query.BaseService;
import dev.davletshin.coreservice.web.dto.PurposeDTO;
import dev.davletshin.coreservice.web.mappers.PurposeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PurposeQueryService implements BaseService<PurposeDTO>, GetListPageable<PurposeDTO> {

    private final PurposeRepository purposeRepository;
    private final PurposeMapper purposeMapper;

    @Override
    @Transactional(readOnly = true)
    public PurposeDTO getById(UUID id) {
        Purpose purpose = purposeRepository.findById(id).orElseThrow(() -> new RuntimeException("Purpose by id not found exception"));
        return purposeMapper.toDTO(purpose);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PurposeDTO> getByRelativeId(UUID relativeId, int offset, int limit) {
        Pageable pageable = PageRequest.of(offset, limit);
        Page<Purpose> purposes = purposeRepository.findByUserId(relativeId, pageable);
        return purposes.hasContent() ? new ArrayList<>(purposeMapper.toDto(purposes.getContent())) : Collections.emptyList();
    }
}
