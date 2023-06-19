package com.nonya.invoice.service;

import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.UserSettings;
import com.nonya.invoice.dao.repository.ContractRepository;
import com.nonya.invoice.dao.repository.UserSettingsRepository;
import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.UserSettingsDto;
import com.nonya.invoice.mapper.ContractMapper;
import com.nonya.invoice.mapper.UserSettingsMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserSettingsService {
    @Autowired
    UserSettingsRepository repository;

    public List<UserSettingsDto> getAll() {

        ArrayList<UserSettings> userSettings =  (ArrayList<UserSettings>) repository.findAll();
        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
        return mapper.toDto(userSettings);
    }

    public UserSettingsDto getById(long id) {
        Optional<UserSettings> op =  repository.findById(id);
        if (op.isPresent()) {
            UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }

}
