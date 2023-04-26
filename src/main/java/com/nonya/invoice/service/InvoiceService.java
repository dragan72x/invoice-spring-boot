package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dao.repository.InvoiceRepository;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.mapper.InvoiceMapper;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Transactional
public class InvoiceService {
    @Autowired
    InvoiceRepository repository;
    public List<InvoiceDto> getAll() {
        ArrayList<Invoice> invoices =  (ArrayList<Invoice>) repository.findAll();
        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);
        return mapper.toDto(invoices);
    }
    public InvoiceDto getLatest() {
        Invoice invoices =  (Invoice) repository.findTopByOrderByIdDesc();
        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);
        return mapper.toDto(invoices);
    }
}
