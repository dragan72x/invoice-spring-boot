package com.nonya.invoice.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dto.InvoiceItemDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class InvoiceRequestDto {
    private Long id;

    @JsonProperty("org")
    private long org;

    @JsonProperty("issuerId")
    private long issuerId;

    @JsonProperty("customerId")
    private long customerId;

    @JsonProperty("contractId")
    private long contractId;

    @JsonProperty("invoiceUser")
    private long invoiceUser;

    @JsonProperty("due")
    @NotNull(message = "Due date cannot be null")
    private Date due;

    @JsonProperty("performed")
    @NotNull(message = "Performed date cannot be null")
    private Date performed;

    @JsonProperty("invoiceItems")
//    @NotEmpty(message = "Invoice items cannot be empty")
    @Valid
    private InvoiceItemDTO[] invoiceItems;

    @JsonProperty("vat")
    // Validate that subtotal, VAT, and total are coherent
    @DecimalMin(value = "0.0", inclusive = false, message = "VAT must be positive")
    private BigDecimal vat = BigDecimal.ZERO;;

    @JsonProperty("subtotal")
    @DecimalMin(value = "0.0", inclusive = false, message = "Subtotal must be positive")
    private BigDecimal subtotal = BigDecimal.ZERO;;

    @JsonProperty("total")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total must be positive")
    private BigDecimal total = BigDecimal.ZERO;;
//    "vat":31200
//            "subtotal":124800
//            "total":156000

    // Custom validation method
    public boolean isValid() {
        // Assuming total = subtotal + vat; customize as necessary
        BigDecimal computedTotal = subtotal.add(vat);
        return computedTotal.compareTo(total) == 0;
    }
}
