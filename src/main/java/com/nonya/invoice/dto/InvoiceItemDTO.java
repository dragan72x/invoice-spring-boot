package com.nonya.invoice.dto;

import com.nonya.invoice.util.validator.ValidInvoiceItem;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ValidInvoiceItem
public class InvoiceItemDTO {
    private String description;
    @NotNull(message = "Quantity cannot be null")
    private Long quantity;

    @NotNull(message = "Rate cannot be null")
    private Long rate;

    @NotNull(message = "Sum cannot be null")
    private Double sum;

    // TODO: You could add a custom validation here to ensure sum = quantity * rate
    // depending on how rate is defined (e.g., as a price per item)
    public boolean isValid() {
        return sum.equals(quantity * rate);
    }
}
