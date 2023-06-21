package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.WorkingHours;
import com.nonya.invoice.dao.repository.WorkingHoursRepository;
import com.nonya.invoice.dto.WorkingHoursDTO;
import com.nonya.invoice.mapper.WorkingHourMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WorkingHoursService {
    @Autowired
    WorkingHoursRepository repository;

    public List<WorkingHoursDTO> getAll() {
        ArrayList<WorkingHours> workingHours =  (ArrayList<WorkingHours>) repository.findAll();
        WorkingHourMapper mapper = Mappers.getMapper(WorkingHourMapper.class);
        return mapper.toDto(workingHours);
    }

    public WorkingHoursDTO getById(long id) {
        Optional<WorkingHours> op =  repository.findById(id);
        if (op.isPresent()) {
            WorkingHourMapper mapper = Mappers.getMapper(WorkingHourMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }

    public WorkingHoursDTO getByMonth(String month) {
        Optional<WorkingHours> op =  repository.findByMonth(month);
        if (op.isPresent()) {
            WorkingHourMapper mapper = Mappers.getMapper(WorkingHourMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }
}
