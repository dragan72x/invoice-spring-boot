package com.nonya.invoice.service;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.entity.Issuer;
import com.nonya.invoice.mapper.IssuerMapper;
import com.nonya.invoice.repository.IssuerRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Transactional
public class IssuerService {
    @Autowired
    IssuerRepository repository;
    public List<IssuerDto> getAll() {
        ArrayList<Issuer> issuers =  (ArrayList<Issuer>) repository.findAll();
        IssuerMapper mapper = Mappers.getMapper(IssuerMapper.class);
        return mapper.toDto(issuers);
    }
}
