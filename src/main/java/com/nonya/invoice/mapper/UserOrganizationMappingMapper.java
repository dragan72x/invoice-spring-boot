package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.UserOrganizationMapping;
import com.nonya.invoice.dao.entity.WorkingHours;
import com.nonya.invoice.dto.UserOrganizationMappingDTO;
import com.nonya.invoice.dto.WorkingHoursDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.mapstruct.Mapper;

@Mapper
public interface UserOrganizationMappingMapper extends EntityMapper<UserOrganizationMappingDTO, UserOrganizationMapping> {
}