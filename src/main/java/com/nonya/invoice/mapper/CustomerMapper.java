package com.nonya.invoice.mapper;

import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.entity.Customer;
import org.mapstruct.Mapper;

@Mapper
public interface CustomerMapper extends EntityMapper<CustomerDto, Customer> {
}