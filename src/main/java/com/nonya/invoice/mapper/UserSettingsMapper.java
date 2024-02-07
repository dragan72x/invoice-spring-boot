package com.nonya.invoice.mapper;

import com.nonya.invoice.dao.entity.Organization;
import com.nonya.invoice.dao.entity.UserSettings;
import com.nonya.invoice.dto.UserSettingsDto;
import com.nonya.invoice.dto.UserSettingsRequestDto;
import com.nonya.invoice.dto.UserSettingsRequestDtoOne;
import com.nonya.invoice.service.OrganizationService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

//@Mapper
//public interface UserSettingsMapper extends EntityMapper<UserSettingsDto, UserSettings> {
//}
@Mapper(componentModel = "spring", uses = {OrganizationService.class})
//public interface UserSettingsMapper extends EntityMapper<UserSettingsDto, UserSettings> {
//
////    @Mapping(source = "invoiceUser.org", target = "invoiceUser.org")
////    UserSettingsDto toDto(UserSettings userSettings);
////
////    @Mapping(source = "invoiceUser.org", target = "invoiceUser.org")
////    UserSettings toEntity(UserSettingsDto userSettingsDto);
////
////    default Organization orgFromId(Long id) {
////        if (id == null) {
////            return null;
////        }
////        // Assume OrganizationService can fetch the Organization entity by ID
////        Organization organization = organizationService.findById(id);
////        return organization;
////    }
//
//
//}
public interface UserSettingsMapper extends EntityMapper<UserSettingsDto, UserSettings> {
    UserSettingsDto toDto(UserSettingsRequestDto requestDto);
    UserSettings toEntity(UserSettingsRequestDto requestDto);
    UserSettings toEntity(UserSettingsRequestDtoOne requestDtoOne);
    UserSettingsRequestDto toRequestDto(UserSettingsDto dto);
//    UserSettingsRequestDto toRequestDto(UserSettingsDto dto);
}
