package com.nonya.invoice.service;

import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.entity.Invoice;
import com.nonya.invoice.entity.Issuer;
import com.nonya.invoice.mapper.InvoiceMapper;
import com.nonya.invoice.mapper.IssuerMapper;
import com.nonya.invoice.repository.IssuerRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@Transactional
public class IssuerService {
    @Autowired
    IssuerRepository repository;

    public List<IssuerDto> getAll() {
        ArrayList<Issuer> issuers = (ArrayList<Issuer>) repository.findAll();
        IssuerMapper mapper = Mappers.getMapper(IssuerMapper.class);
        return mapper.toDto(issuers);
    }

//    public InvoiceDto getLatest() {
//        Invoice invoice = (Invoice) repository.findAll();
//        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);
//        return mapper.toDto(invoice);
//    }

    public IssuerDto get(Long id) {
        Optional<Issuer> op =  repository.findById(id);

        if (op.isPresent()) {
            IssuerMapper mapper = Mappers.getMapper(IssuerMapper.class);
            return mapper.toDto(op.get());
        }
        return null; // new IssuerDto();
    }
}
