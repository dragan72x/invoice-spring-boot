package com.nonya.invoice.mapper;

import com.nonya.invoice.dto.IssuerDto;
import com.nonya.invoice.dao.entity.Issuer;
import org.mapstruct.Mapper;

//@Mapper(componentModel = "spring")
@Mapper
public interface IssuerMapper extends EntityMapper<IssuerDto, Issuer> {
//@Mapper( nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS )
//public interface IssuerMapper {
//    List<IssuerDto> map(List<Issuer> issuers);
//    IssuerDto  map(Issuer issuer);

}