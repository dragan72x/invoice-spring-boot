//package com.nonya.invoice.controller;
//
//import com.nonya.invoice.dto.request.InvoiceRequestDto;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
//import org.springframework.test.web.reactive.server.WebTestClient;
////@SpringBootTest(classes = RfqController.class, webEnvironment =SpringBootTest.WebEnvironment.RANDOM_PORT)
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@AutoConfigureWebTestClient
//public class InvoiceIntegrationTest {
//
//    @Autowired
//    private WebTestClient webTestClient;
//
//    @Test
//    public void testSaveInvoice() {
//        InvoiceRequestDto requestDto = new InvoiceRequestDto();
//        // Populate your DTO
//
//        webTestClient.post().uri("/orgs/{orgId}/invoices", 1)
//                .bodyValue(requestDto)
//                .exchange()
//                .expectStatus().isOk();
//        // Further assertions as needed
//    }
//}
