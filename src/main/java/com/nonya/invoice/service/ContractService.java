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
import java.util.Optional;

@Service
public class ContractService {
    @Autowired
    ContractRepository repository;

    public List<ContractDto> getAll() {
        ArrayList<Contract> contracts =  (ArrayList<Contract>) repository.findAll();
        ContractMapper mapper = Mappers.getMapper(ContractMapper.class);
        return mapper.toDto(contracts);
    }

    public ContractDto getById(long id) {
        Optional<Contract> op =  repository.findById(id);
        if (op.isPresent()) {
            ContractMapper mapper = Mappers.getMapper(ContractMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }

    public ContractDto getLatest(long id) {
        Optional<Contract> op =  repository.findById(id);
        if (op.isPresent()) {
            ContractMapper mapper = Mappers.getMapper(ContractMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }
}
