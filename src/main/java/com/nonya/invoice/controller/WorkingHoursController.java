package com.nonya.invoice.controller;

import com.nonya.invoice.dto.WorkingHoursDTO;
import com.nonya.invoice.service.WorkingHoursService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController()
@RequestMapping("/orgs/{orgId}/workinghours")
@Slf4j
public class WorkingHoursController {
    @Autowired
    WorkingHoursService service;

    @GetMapping("/{id}")
    public WorkingHoursDTO getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    @GetMapping()
    public List<WorkingHoursDTO> getByMonth(@RequestParam(value = "month", required = false) String month) {
        if (month != null) {
            WorkingHoursDTO dto = service.getByMonth(month);
            WorkingHoursDTO[] arr = {dto};
            return Arrays.stream(arr).toList();

        } else {
            return service.getAll();
        }
    }
}
