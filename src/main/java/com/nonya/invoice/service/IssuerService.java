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
    public List<IssuerDto> getIssuers() {
        ArrayList<Issuer> issuers =  (ArrayList<Issuer>) repository.findAll();
//        List<ContractDto> dtos = contracts.stream().map(customer -> modelMapper.map(customer, ContractDto.class)).collect(Collectors.toList());
//        return dtos;
        IssuerMapper mapper = Mappers.getMapper(IssuerMapper.class);
//        List<IssuerDto> ldebug = mapper.toDto(issuers);
        return mapper.toDto(issuers);
//        return mapper.toDto(issuers);
    }
}
