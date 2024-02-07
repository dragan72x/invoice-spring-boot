package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dao.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepository organizationRepository;

    public Organization findById(Long id) {
        return organizationRepository.findById(id).orElse(null); // or throw an exception based on your logic
    }
}
