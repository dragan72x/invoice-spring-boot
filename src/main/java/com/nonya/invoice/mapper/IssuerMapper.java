package com.nonya.invoice.mapper;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.entity.Issuer;

@Mapper(componentModel = "spring")
public interface IssuerMapper extends EntityMapper<IssuerDto, Issuer> {
}