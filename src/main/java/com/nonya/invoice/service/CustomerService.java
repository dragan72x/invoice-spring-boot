package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.Customer;
import com.nonya.invoice.dao.repository.ContractRepository;
import com.nonya.invoice.dao.repository.CustomerRepository;
import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.mapper.ContractMapper;
import com.nonya.invoice.mapper.CustomerMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository repository;

    @Autowired
    ContractRepository contractRepository;

    public List<CustomerDto> getAll() {
//        ArrayList<Customer> customers =  (ArrayList<Customer>) customerRepository.findAll();
////        List<CustomerDto> dtos = customers.stream().map(customer -> modelMapper.map(customer, CustomerDto.class)).collect(Collectors.toList());
////         return dtos;
//        return null;

        ArrayList<Customer> customers =  (ArrayList<Customer>) repository.findAll();
        CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);
        return mapper.toDto(customers);
    }

    public CustomerDto getCurrent() {
        Optional<Customer> op = repository.findByDefaultFieldTrue();
        if (op.isPresent()) {
            CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }

    public ContractDto getContract(long customer) {
        Contract contract =  contractRepository.findAllContracts(customer);
        ContractMapper mapper = Mappers.getMapper(ContractMapper.class);
        return mapper.toDto(contract);

//
////        return contractRepository.findByCustomerAndDefaultField(customer, true);
////        List<String> debug =  contractRepository.findByCustomerAndDefaultField(customer, true);
////        Collection<Contract> debug =  contractRepository.findAllContracts(customer);
//        Contract debug =  contractRepository.findAllContracts(customer);
//
//        return "debug";
    }
}
