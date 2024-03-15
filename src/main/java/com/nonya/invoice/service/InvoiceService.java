package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Invoice;
import com.nonya.invoice.dao.entity.InvoiceItem;
import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dao.repository.CustomerRepository;
import com.nonya.invoice.dao.repository.InvoiceItemRepository;
import com.nonya.invoice.dao.repository.InvoiceRepository;
import com.nonya.invoice.dao.repository.IssuerRepository;
import com.nonya.invoice.dao.repository.OrganizationRepository;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceItemDTO;
import com.nonya.invoice.dto.InvoiceRequestDto;
import com.nonya.invoice.mapper.InvoiceItemMapper;
import com.nonya.invoice.mapper.InvoiceMapper;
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
public class InvoiceService {
    @Autowired
    InvoiceRepository invoiceRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    IssuerRepository issuerRepository;

    @Autowired
    InvoiceItemRepository invoiceItemRepository;

    @Autowired
    OrganizationRepository organizationRepository;

    public List<InvoiceDto> getAll() {
        ArrayList<Invoice> invoices = (ArrayList<Invoice>) invoiceRepository.findAll();
        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);
        return mapper.toDto(invoices);
    }

    public InvoiceDto getLatest(String orgName) {
//        Invoice invoices = invoiceRepository.findTopByOrderByIdDesc();
        Optional<Organization> opOrg = organizationRepository.findByName(orgName);
        Organization org = null;
        if (opOrg.isPresent()) {
            org = opOrg.get();
        }
//        Invoice invoices = invoiceRepository.findTopByOrgOrderByIdDesc(org.getId());
        Invoice invoices = invoiceRepository.findTopByOrgOrderByNbrDesc(org.getId());
        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);
        return mapper.toDto(invoices);
    }

    //todo use builder
    @Transactional
    public void saveInvoice(InvoiceRequestDto invoiceRequestDto) {
//        Invoice latestInvoice = invoiceRepository.findTopByOrderByIdDesc();
        Invoice latestInvoice = invoiceRepository.findTopByOrgOrderByNbrDesc(invoiceRequestDto.getOrg());
        long invoiceNumber = latestInvoice.getNbr() + 1;
        InvoiceMapper mapper = Mappers.getMapper(InvoiceMapper.class);

        InvoiceDto invoiceDto = new InvoiceDto();
        invoiceDto.setOrg(invoiceRequestDto.getOrg());
        invoiceDto.setCustomer(invoiceRequestDto.getCustomerId());
        invoiceDto.setIssuer(invoiceRequestDto.getIssuerId());
        invoiceDto.setInvoiceUser(invoiceRequestDto.getInvoiceUser());
        invoiceDto.setDue(invoiceRequestDto.getDue());
        invoiceDto.setExecuted(invoiceRequestDto.getPerformed());
//        invoiceDto.setCreated(invoiceRequestDto.getCreated());
        invoiceDto.setSubtotal(invoiceRequestDto.getSubtotal());
        //todo: verify that the calculation are correct done. By calculating your self
        invoiceDto.setVat(invoiceRequestDto.getVat());
        invoiceDto.setTotal(invoiceRequestDto.getTotal());
        Invoice entity = mapper.toEntity(invoiceDto);
        entity.setNbr(invoiceNumber);
        Invoice ent = invoiceRepository.save(entity);

        InvoiceItemMapper itemMapper = Mappers.getMapper(InvoiceItemMapper.class);
        for (InvoiceItemDTO d : invoiceRequestDto.getInvoiceItems()) {
            InvoiceItem e = itemMapper.toEntity(d);
            e.setInvoice(ent.getId());
            invoiceItemRepository.save(e);
        }
    }
}
