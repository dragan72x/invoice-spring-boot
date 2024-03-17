package com.nonya.invoice.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dto.UserSettingsDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserSettingsRequestDto {
    @JsonProperty("userSettings")
    private UserSettingsDto[] userSettingsDto;
}
