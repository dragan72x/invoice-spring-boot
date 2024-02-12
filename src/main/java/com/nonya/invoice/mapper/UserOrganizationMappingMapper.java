package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.UserOrganizationMapping;
import com.nonya.invoice.dto.UserOrganizationMappingDTO;
import org.mapstruct.Mapper;

@Mapper
public interface UserOrganizationMappingMapper extends EntityMapper<UserOrganizationMappingDTO, UserOrganizationMapping> {
}