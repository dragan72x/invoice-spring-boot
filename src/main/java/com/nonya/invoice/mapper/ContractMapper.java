package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dto.ContractDto;
import org.mapstruct.Mapper;

@Mapper
public interface ContractMapper extends EntityMapper<ContractDto, Contract> {
}