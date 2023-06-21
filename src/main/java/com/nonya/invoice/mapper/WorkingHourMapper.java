package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.WorkingHours;
import com.nonya.invoice.dto.WorkingHoursDTO;
import org.mapstruct.Mapper;

@Mapper
public interface WorkingHourMapper extends EntityMapper<WorkingHoursDTO, WorkingHours> {
}