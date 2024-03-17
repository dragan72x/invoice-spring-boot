package com.nonya.invoice.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dto.ContractDto;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceItemDTO;
import com.nonya.invoice.dto.IssuerDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class TemplateResponseDto {

    @JsonProperty("invoice")
    InvoiceDto invoice;

    @JsonProperty("customer")
    CustomerDto customerDto;

    @JsonProperty("issuer")
    IssuerDto issuerDto;

    @JsonProperty("contract")
    ContractDto contractDto;

    @JsonProperty("invoiceItems")
    List<InvoiceItemDTO> invoiceItems;
}

//export interface Invoice {
//    id?: number
//    issuer: Issuer
//    customer: Customer
//    contract: Contract
//    invoiceNumber: number
//    created: string
//    due: string
//    performed: string
//    invoiceItems: InvoiceItem[]
//    // InvoiceItems: InvoiceItem[]
//
//    vat: number
//    subtotal: number
//    total: number
//}