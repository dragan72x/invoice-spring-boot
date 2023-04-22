package com.nonya.invoice.controller;

import com.nonya.invoice.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("customer")
public class ContractController {
    @Autowired
    ContractRepository contractRepository;


//    @GetMapping()
//    public ArrayList<Contract> get() {
////        Contract contracts  = (ArrayList<Contract>)contractRepository.findAll();
//        return (ArrayList<Contract>)contractRepository.findAll();
////        Optional<User> user = userService.getById(id);
////        if (user.isPresent()) {
////            return new ResponseEntity<>(user.get(), HttpStatus.OK);
////        } else {
////            throw new RecordNotFoundException();
////        }
//    }
//
//    @Autowired
//    CustomerService customerService;
//    @GetMapping("/all")
//    public List<CustomerDto> getSlash() {
//        return customerService.getCustomers();
//    }
}
