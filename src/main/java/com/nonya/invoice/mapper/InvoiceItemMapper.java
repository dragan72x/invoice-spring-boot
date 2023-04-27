package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dao.entity.InvoiceItem;
import com.nonya.invoice.dto.InvoiceItemDTO;
import org.mapstruct.Mapper;

@Mapper
public interface InvoiceItemMapper extends EntityMapper<InvoiceItemDTO, InvoiceItem> {
}