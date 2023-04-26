package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.repository.ContractRepository;
import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.mapper.ContractMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ContractService {
    @Autowired
    ContractRepository repository;

    public List<ContractDto> getAll() {
        ArrayList<Contract> issuers =  (ArrayList<Contract>) repository.findAll();
        ContractMapper mapper = Mappers.getMapper(ContractMapper.class);
        return mapper.toDto(issuers);
    }
}
