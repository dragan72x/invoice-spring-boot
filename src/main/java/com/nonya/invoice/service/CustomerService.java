package com.nonya.invoice.service;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.entity.Contract;
import com.nonya.invoice.entity.Customer;
import com.nonya.invoice.repository.ContractRepository;
import com.nonya.invoice.repository.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<CustomerDto> getCustomers() {
        ArrayList<Customer> customers =  (ArrayList<Customer>) customerRepository.findAll();
        List<CustomerDto> dtos = customers.stream().map(customer -> modelMapper.map(customer, CustomerDto.class)).collect(Collectors.toList());
         return dtos;
    }

}
