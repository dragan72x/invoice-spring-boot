package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.Customer;
import com.nonya.invoice.dao.entity.InvoiceUser;
import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dao.entity.UserSettings;
import com.nonya.invoice.dao.repository.ContractRepository;
import com.nonya.invoice.dao.repository.CustomerRepository;
import com.nonya.invoice.dao.repository.InvoiceUserRepository;
import com.nonya.invoice.dao.repository.OrganizationRepository;
import com.nonya.invoice.dao.repository.UserSettingsRepository;
import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.mapper.ContractMapper;
import com.nonya.invoice.mapper.CustomerMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
@Service
public class CustomerService {
    @Autowired
    CustomerRepository repository;
    @Autowired
    ContractRepository contractRepository;
    @Autowired
    UserSettingsService userSettingsService;
    @Autowired
    UserSettingsRepository userSettingsRepository;
    @Autowired
    InvoiceUserRepository invoiceUserRepository;
    @Autowired
    OrganizationRepository organizationRepository;
    @Value("${app.db.queryKey.activeCustomer}")
    private String activeCustomer;

    public List<CustomerDto> getAll() {
//        ArrayList<Customer> customers =  (ArrayList<Customer>) customerRepository.findAll();
////        List<CustomerDto> dtos = customers.stream().map(customer -> modelMapper.map(customer, CustomerDto.class)).collect(Collectors.toList());
////         return dtos;
//        return null;

        ArrayList<Customer> customers = (ArrayList<Customer>) repository.findAll();
        CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);
        return mapper.toDto(customers);
    }

    public CustomerDto getCurrent(String orgName, String userName) {
        Optional<Organization> opOrg = organizationRepository.findByName(orgName);
        Organization org = null;
        if (opOrg.isPresent()) {
            org = opOrg.get();
        }
        Optional<InvoiceUser> invoiceUserOp = invoiceUserRepository.findByNameIgnoreCaseAndOrgId(userName, org.getId());
        InvoiceUser invoiceUser = null;
        if (invoiceUserOp.isPresent()) {
            invoiceUser = invoiceUserOp.get();
        }

        Optional<UserSettings> opSettings = userSettingsRepository.findByInvoiceUserIdAndOrgIdAndKey(org.getId(), invoiceUser.getId(), activeCustomer);
        UserSettings us = null;
        if (opSettings.isPresent()) {
            us = opSettings.get();
        }
//        Optional<Customer> opCustomer = repository.findByDefaultFieldTrue();
        Optional<Customer> opCustomer = repository.findById(us.getInvoiceUser().getId());
        if (opCustomer.isPresent()) {
            CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);
            return mapper.toDto(opCustomer.get());
        }
        return null;
    }

    public ContractDto getContract(long customer) {
        Contract contract = contractRepository.findAllContracts(customer);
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
