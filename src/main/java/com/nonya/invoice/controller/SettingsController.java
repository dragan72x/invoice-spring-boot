package com.nonya.invoice.controller;

import com.nonya.invoice.dto.UserSettingsDto;
import com.nonya.invoice.dto.request.UserSettingsRequestDto;
import com.nonya.invoice.dto.request.UserSettingsRequestDtoOne;
import com.nonya.invoice.dto.request.UserSettingsResponseDto;
import com.nonya.invoice.jwt.CustomJwt;
import com.nonya.invoice.service.UserSettingsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController()
@RequestMapping("/orgs/{org}/settings")
@Slf4j
public class SettingsController {
    @Autowired
    UserSettingsService service;

    @GetMapping("")
    public ResponseEntity<UserSettingsResponseDto> getSettings(@PathVariable("org") String org) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if (authentication == null || !(authentication.getPrincipal() instanceof CustomJwt)) {
//            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
//        }
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
        String username = jwt.getUserName(); // Extract the username
        UserSettingsResponseDto response = service.getAllByOrgIdAndUsername(org, username); // Pass orgId and username to service
        return ResponseEntity.ok(response);
    }

    //    @GetMapping("")
//    public UserSettingsResponseDto get(@PathVariable("org") String orgName) throws JsonProcessingException {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if (authentication == null || !(authentication.getPrincipal() instanceof CustomJwt)) {
//            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
//        }
//        CustomJwt jwt = (CustomJwt) authentication.getPrincipal();
////        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
//        String username = jwt.getUserName(); // Extract the username
//        return service.getAllByOrgIdAndUsername(orgName, username); // Pass orgId and username to service
//    }
//    @GetMapping("")
//    public Map<String, UserSettingsDto> get() {
////        todo filter by user, next version
//        var jwt = (CustomJwt) SecurityContextHolder.getContext().getAuthentication();
//        return service.getAll();
//    }
    @GetMapping("/{id}")
    public UserSettingsDto getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public void addOne(@PathVariable("org") String org, @RequestBody UserSettingsRequestDtoOne userSettingsRequestDtoOne) {
        System.out.print(" ");
        System.out.print(userSettingsRequestDtoOne);
        service.save(userSettingsRequestDtoOne, org);
    }

    @PostMapping(value = "/bulk", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public void add(@RequestBody UserSettingsRequestDto requestModel) {
        System.out.print(" ");
        System.out.print(requestModel);
        service.saveSettings(requestModel);
    }

}
