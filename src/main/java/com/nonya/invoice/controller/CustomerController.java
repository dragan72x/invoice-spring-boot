package com.nonya.invoice.controller;

import com.nonya.invoice.dto.Customer;
import com.nonya.invoice.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("customer")
public class CustomerController {
    @Autowired
    ContractRepository contractRepository;

    @GetMapping
    public void getCustomer() {

    }
//    @GetMapping()
//    public Customer getById() {
//        Customer dto = contractRepository
//        Optional<User> user = userService.getById(id);
//        if (user.isPresent()) {
//            return new ResponseEntity<>(user.get(), HttpStatus.OK);
//        } else {
//            throw new RecordNotFoundException();
//        }
//    }
}
