package com.nonya.invoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class WorkingHoursDTO {
    private Long id;
    private Long year;
    private String month;
    private Long workingDays;
    private Long workingHours;
}
