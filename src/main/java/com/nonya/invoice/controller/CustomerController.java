package com.nonya.invoice.controller;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.entity.Contract;
import com.nonya.invoice.repository.ContractRepository;
import com.nonya.invoice.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController()
@RequestMapping("customer")
public class CustomerController {
    @Autowired
    ContractRepository contractRepository;


    @GetMapping()
    public ArrayList<Contract> get() {
//        Contract contracts  = (ArrayList<Contract>)contractRepository.findAll();
        return (ArrayList<Contract>)contractRepository.findAll();
//        Optional<User> user = userService.getById(id);
//        if (user.isPresent()) {
//            return new ResponseEntity<>(user.get(), HttpStatus.OK);
//        } else {
//            throw new RecordNotFoundException();
//        }
    }

    @Autowired
    CustomerService customerService;
    @GetMapping("/all")
    public List<CustomerDto> getSlash() {
        return customerService.getCustomers();
    }
}
