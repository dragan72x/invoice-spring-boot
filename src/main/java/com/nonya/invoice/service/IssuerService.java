package com.nonya.invoice.service;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.entity.Issuer;
import com.nonya.invoice.mapper.IssuerMapper;
import com.nonya.invoice.repository.IssuerRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@Transactional
public class IssuerService {
    private final IssuerRepository repository;
    private final IssuerMapper issuerMapper;

    public IssuerService(IssuerRepository repository, IssuerMapper issuerMapper) {
        this.repository = repository;
        this.issuerMapper = issuerMapper;
    }

    public IssuerDto save(IssuerDto issuerDto) {
        Issuer entity = issuerMapper.toEntity(issuerDto);
        return issuerMapper.toDto(repository.save(entity));
    }

    public void deleteById(long id) {
        repository.deleteById(id);
    }

    public IssuerDto findById(long id) {
        return issuerMapper.toDto(repository.findById(id).orElseThrow(ResourceNotFoundException::new));
    }

    public Page<IssuerDto> findByCondition(IssuerDto issuerDto, Pageable pageable) {
        Page<Issuer> entityPage = repository.findAll(pageable);
        List<Issuer> entities = entityPage.getContent();
        return new PageImpl<>(issuerMapper.toDto(entities), pageable, entityPage.getTotalElements());
    }

    public IssuerDto update(IssuerDto issuerDto, Long id) {
        IssuerDto data = findById(id);
        Issuer entity = issuerMapper.toEntity(issuerDto);
        BeanUtil.copyProperties(data, entity);
        return save(issuerMapper.toDto(entity));
    }
}