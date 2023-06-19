package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.UserSettings;
import com.nonya.invoice.dto.UserSettingsDto;
import org.mapstruct.Mapper;

@Mapper
public interface UserSettingsMapper extends EntityMapper<UserSettingsDto, UserSettings> {
}