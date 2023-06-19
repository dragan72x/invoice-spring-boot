package com.nonya.invoice.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nonya.invoice.dto.CustomerDto;
import com.nonya.invoice.dto.InvoiceDto;
import com.nonya.invoice.dto.InvoiceItemDTO;
import com.nonya.invoice.dto.InvoiceRequestDto;
import com.nonya.invoice.dto.IssuerDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import static org.junit.jupiter.api.Assertions.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import java.math.BigDecimal;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.BEFORE_TEST_METHOD;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@SqlGroup({
        @Sql(value = "classpath:init-invoice-data.sql", executionPhase = BEFORE_TEST_METHOD)
})
class InvoiceControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Value(value = "${local.server.port}")
    private int port;

    @Test
    void getAll() {
        List<InvoiceDto> result = this.restTemplate.getForObject("http://localhost:" + port + "/invoices", List.class);

        assertThat(result.size()).isEqualTo(4);
        System.out.print(" ");
//        assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/invoices",
//                String.class)).contains("Hello, World");

    }
    @Test
    void getLatest() {
//        assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/invoices?state=latest",
//                String.class)).contains("Hello, World");
        List<InvoiceDto> result = this.restTemplate.getForObject("http://localhost:" + port + "/invoices?state=latest", List.class);

        assertThat(result.size()).isEqualTo(1);

    }
    @Test
    void postInvoice() {
//        assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/invoices?state=latest",
//                String.class)).contains("Hello, World");
        CustomerDto customerDto = new CustomerDto();
        IssuerDto issuerDto = new IssuerDto();

        BigDecimal quantity = new BigDecimal(156);
        BigDecimal rate = new BigDecimal(800);
        InvoiceItemDTO item1 = new InvoiceItemDTO("IT-Konsult", quantity, rate);
        InvoiceItemDTO invoiceItems [] = new InvoiceItemDTO[]{item1};

//        InvoiceRequestDto reqObj = new InvoiceRequestDto();
//
//        HttpEntity<String> request =
//            new HttpEntity<String>(personJsonObject.toString(), headers);

//        String personResultAsJsonStr =
//            restTemplate.postForObject(createPersonUrl, request, String.class);

//        HttpEntity<String> request =
//            new HttpEntity<String>(personJsonObject.toString(), headers);

        InvoiceRequestDto invReq = new InvoiceRequestDto();
        invReq.setInvoiceItems(invoiceItems);

        HttpEntity<InvoiceRequestDto> request = new HttpEntity<InvoiceRequestDto>(invReq);

        List<InvoiceDto> result = this.restTemplate.postForObject("http://localhost:" + port + "/invoices", request, List.class);

        assertThat(result.size()).isEqualTo(1);

    }



    @Test
    void save() {
    }
}