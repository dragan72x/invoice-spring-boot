package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dto.InvoiceDto;
import org.mapstruct.Mapper;

//@Mapper(componentModel = "spring")
@Mapper
public interface InvoiceMapper extends EntityMapper<InvoiceDto, Invoice> {
}