package com.nonya.invoice.service;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractService {
    @Autowired
    ContractRepository contractRepository;

//    @Autowired
//    private ModelMapper modelMapper;

    public List<ContractDto> getCustomers() {
//        ArrayList<Contract> contracts =  (ArrayList<Contract>) contractRepository.findAll();
//        List<ContractDto> dtos = contracts.stream().map(customer -> modelMapper.map(customer, ContractDto.class)).collect(Collectors.toList());
//        return dtos;

        return null;
    }
}
