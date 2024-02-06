package com.nonya.invoice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserSettingsResponseDto {
    @JsonProperty("userSettings")
    private List<UserSettingsDto> userSettingsDto ;
}
