package com.nonya.invoice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;

import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.BEFORE_TEST_METHOD;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@SqlGroup({
        @Sql(value = "classpath:init-data.sql", executionPhase = BEFORE_TEST_METHOD)
})
class ContractControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Value(value = "${local.server.port}")
    private int port;

//    @Value(value = "${local.server.address}")
//    private String serverAddress;
    @Test
//    @SqlGroup({
//            @Sql(value = "classpath:init-data.sql", executionPhase = BEFORE_TEST_METHOD)
//    })
    void get() {

//        assertThat(this.restTemplate.getForObject("http://localhost:" + port + "/contracts",
//                String.class)).contains("Hello, World");

//        final String baseUrl = serverAddress + ":" + port + "/tollfees";
//        URI uri = new URI(baseUrl);
//        Date[] dates = {
//                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2013-01-14 21:00:00"),
//                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2013-03-26 14:25:00"),
//                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse("2013-03-28 14:07:27"),
//        };
//
//        TaxReqest req = new TaxReqest(VehiclesTypes.CAR.getType(), dates);
//
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            String res = this.restTemplate.postForObject(uri, req, String.class);
//            TaxResponse tr = mapper.readValue(res, TaxResponse.class);
//            Assertions.assertEquals(16, tr.getTotalFee());
//        } catch (Exception ex) {
//            System.out.println(ex);
//        }
    }

    @Test
    void getById() {
    }

    @Test
    void getLatest() {
    }
}