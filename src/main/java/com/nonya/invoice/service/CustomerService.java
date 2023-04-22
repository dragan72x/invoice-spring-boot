package com.nonya.invoice.service;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

//    @Autowired
//    private ModelMapper modelMapper;

    public List<CustomerDto> getCustomers() {
//        ArrayList<Customer> customers =  (ArrayList<Customer>) customerRepository.findAll();
//        List<CustomerDto> dtos = customers.stream().map(customer -> modelMapper.map(customer, CustomerDto.class)).collect(Collectors.toList());
//         return dtos;
        return null;
    }

}
