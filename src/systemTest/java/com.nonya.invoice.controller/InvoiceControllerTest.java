package com.nonya.invoice.controller;

import com.nonya.invoice.dto.request.InvoiceRequestDto;
import com.nonya.invoice.service.InvoiceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

//@WebMvcTest(InvoiceController.class)
//public class InvoiceControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private InvoiceService invoiceService; // Assuming a service layer exists
//
//    @Test
//    public void testSaveInvoice() throws Exception {
//        // Setup your test data
//        InvoiceRequestDto requestDto = new InvoiceRequestDto(); // Populate your DTO
//        String requestJson = /* Convert requestDto to JSON */;
//
//        mockMvc.perform(post("/orgs/{orgId}/invoices", 1)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(requestJson))
//                .andExpect(status().isOk());
//        // Further assertions as needed
//    }
//}

