package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Customer;
import com.nonya.invoice.dto.CustomerDto;
import org.mapstruct.Mapper;

@Mapper
public interface CustomerMapper extends EntityMapper<CustomerDto, Customer> {
}