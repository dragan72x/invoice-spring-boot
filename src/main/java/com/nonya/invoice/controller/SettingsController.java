package com.nonya.invoice.controller;

import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.UserSettingsDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.service.ContractService;
import com.nonya.invoice.service.UserSettingsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController()
@RequestMapping("/orgs/{orgId}/settings")
@Slf4j
public class SettingsController {
    @Autowired
    UserSettingsService service;

    @GetMapping("")
    public Map<String, UserSettingsDto> get() {
//        todo filter by user, next version
        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
        return service.getAll();
    }
    @GetMapping("/{id}")
    public UserSettingsDto getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

}
