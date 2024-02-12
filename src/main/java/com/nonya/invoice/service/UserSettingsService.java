package com.nonya.invoice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.nonya.invoice.dao.entity.Contract;
import com.nonya.invoice.dao.entity.InvoiceUser;
import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dao.entity.UserSettings;
import com.nonya.invoice.dao.repository.ContractRepository;
import com.nonya.invoice.dao.repository.InvoiceUserRepository;
import com.nonya.invoice.dao.repository.OrganizationRepository;
import com.nonya.invoice.dao.repository.UserSettingsRepository;
import com.nonya.invoice.dto.*;
import com.nonya.invoice.mapper.ContractMapper;
import com.nonya.invoice.mapper.IssuerMapper;
import com.nonya.invoice.mapper.UserSettingsMapper;
import jakarta.transaction.Transactional;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserSettingsService {
    @Autowired
    UserSettingsRepository repository;

    @Autowired
    InvoiceUserRepository invoiceUserRepository;
    @Autowired
    OrganizationRepository organizationRepository;

    public UserSettingsResponseDto getAllByOrgIdAndUsername(String orgName, String userName) {
        Optional<Organization> op = organizationRepository.findByName(orgName);
        Organization org = null;
        if (op.isPresent()) {
            org = op.get();
        }
        Optional<InvoiceUser> invoiceUserOp = invoiceUserRepository.findByNameIgnoreCaseAndOrgId(userName, org.getId());
        InvoiceUser invoiceUser = null;
        if (invoiceUserOp.isPresent()) {
            invoiceUser = invoiceUserOp.get();
        }

        List<UserSettings> userSettings = repository.findByInvoiceUserIdAndOrgId(invoiceUser.getId(), org.getId());
//        List<UserSettings> userSettings = repository.findByInvoiceUserIdAndOrgId(1L, 1);
        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
        List<UserSettingsDto> list = mapper.toDto(userSettings);
        return new UserSettingsResponseDto(list);
    }
//    public UserSettingsResponseDto getAllByOrgIdAndUsername(String orgName, String userName) throws JsonProcessingException {
//        List<UserSettings> userSettings = repository.findByInvoiceUserNameAndOrgName(userName, orgName);
//        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
//        List<UserSettingsDto> list = mapper.toDto(userSettings);
//        UserSettingsResponseDto userSettingsResponseDto = new UserSettingsResponseDto();
//        userSettingsResponseDto.setUserSettingsDto(list);
//        return userSettingsResponseDto;
//    }
    public Map<String, UserSettingsDto> getAll() {

        ArrayList<UserSettings> userSettings =  (ArrayList<UserSettings>) repository.findAll();
        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
        List<UserSettingsDto> list = mapper.toDto(userSettings);
        Map<String, UserSettingsDto> map =
            list.stream().collect(Collectors.toMap(UserSettingsDto::getKey, item -> item));
        return map;
//        Set<String> set = new HashSet<>(Arrays.stream(list).collect(Collectors.toSet()));
//        Set<String> set = new HashSet<>(list.stream().collect(Collectors.toSet()));
//        HashSet<String> hashSet = (HashSet<String>)list.stream().collect(Collectors.toSet());

//        return mapper.toDto(userSettings);
    }

    public UserSettingsDto getById(long id) {
        Optional<UserSettings> op =  repository.findById(id);
        if (op.isPresent()) {
            UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
            return mapper.toDto(op.get());
        }
        return null;
    }


    @Transactional
    public void save(UserSettingsRequestDtoOne userSettingsRequestDtoOne, String org) {
//        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
//        UserSettings entity = mapper.toEntity(userSettingsRequestDtoOne);
        UserSettings entity = new UserSettings();
        InvoiceUser invoiceUser = invoiceUserRepository.getReferenceById(userSettingsRequestDtoOne.getInvoiceUser());
        Optional<Organization> op = organizationRepository.findByName(org);
        if (op.isPresent()) {
            entity.setOrg(op.get());
        }
        entity.setInvoiceUser(invoiceUser);
        entity.setKey(userSettingsRequestDtoOne.getKey());
        entity.setValue(userSettingsRequestDtoOne.getValue());
        repository.save(entity);
    }

    @Transactional
    public void saveSettings(UserSettingsRequestDto userSettingsRequestDto) {
        UserSettingsMapper mapper = Mappers.getMapper(UserSettingsMapper.class);
        UserSettings entity = mapper.toEntity(userSettingsRequestDto);
        repository.save(entity);
    }
}
