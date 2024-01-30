package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dto.OrganizationDTO;
import org.mapstruct.Mapper;

@Mapper
public interface OrganizationMapper extends EntityMapper<OrganizationDTO, Organization> {
}