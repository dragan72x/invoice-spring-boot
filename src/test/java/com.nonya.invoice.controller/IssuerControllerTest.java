//package com.nonya.invoice.controller;
//
//import ch.qos.logback.core.joran.util.beans.BeanUtil;
//import com.nonya.invoice.controller.CustomUtils;
//import com.nonya.invoice.controller.IssuerController;
//import com.nonya.invoice.dto.IssuerDto;
//import com.nonya.invoice.entity.Issuer;
//import com.nonya.invoice.mapper.EntityMapper;
//import com.nonya.invoice.mapper.IssuerMapper;
//import com.nonya.invoice.service.IssuerService;
//import org.hamcrest.Matchers;
//import org.hamcrest.core.Is;
//import org.junit.jupiter.api.BeforeEach;
//import org.mockito.ArgumentMatchers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.ResultActions;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//import org.springframework.test.web.servlet.setup.MockMvcBuilders;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.Arrays;
//import java.util.Collections;
//
//@Transactional
//public class IssuerControllerTest {
//    private static final String ENDPOINT_URL = "/api/issuer";
//    @InjectMocks
//    private IssuerController issuerController;
//    @Mock
//    private IssuerService issuerService;
//    private MockMvc mockMvc;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.initMocks(this);
//        mockMvc = MockMvcBuilders
//                .standaloneSetup(issuerController)
//                //.setCustomArgumentResolvers(new PageableHandlerMethodArgumentResolver())
//                //.addFilter(CustomFilter::doFilter)
//                .build();
//    }
//
//    @Test
//    public void findAllByPage() throws Exception {
//        Page<IssuerDto> page = new PageImpl<>(Collections.singletonList(IssuerBuilder.getDto()));
//
//        Mockito.when(issuerService.findByCondition(ArgumentMatchers.any(), ArgumentMatchers.any())).thenReturn(page);
//
//        ResultActions resultActions = mockMvc.perform(MockMvcRequestBuilders.get(ENDPOINT_URL)
//                        .accept(MediaType.APPLICATION_JSON))
//                .andDo(MockMvcResultHandlers.print())
//                .andExpect(MockMvcResultMatchers.status().isOk())
//                .andExpect(MockMvcResultMatchers.jsonPath("$.data.content", Matchers.hasSize(1)));
//
//        Mockito.verify(issuerService, Mockito.times(1)).findByCondition(ArgumentMatchers.any(), ArgumentMatchers.any());
//        Mockito.verifyNoMoreInteractions(issuerService);
//
//    }
//
//    @Test
//    public void getById() throws Exception {
//        Mockito.when(issuerService.findById(ArgumentMatchers.anyLong())).thenReturn(IssuerBuilder.getDto());
//
//        mockMvc.perform(MockMvcRequestBuilders.get(ENDPOINT_URL + "/1"))
//                .andExpect(MockMvcResultMatchers.status().isOk())
//                .andExpect(MockMvcResultMatchers.content()
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(MockMvcResultMatchers.jsonPath("$.id", Is.is(1)));
//        Mockito.verify(issuerService, Mockito.times(1)).findById("1");
//        Mockito.verifyNoMoreInteractions(issuerService);
//    }
//
//    @Test
//    public void save() throws Exception {
//        Mockito.when(issuerService.save(ArgumentMatchers.any(IssuerDto.class))).thenReturn(IssuerBuilder.getDto());
//
//        mockMvc.perform(
//                        MockMvcRequestBuilders.post(ENDPOINT_URL)
//                                .contentType(MediaType.APPLICATION_JSON)
//                                .content(CustomUtils.asJsonString(IssuerBuilder.getDto())))
//                .andExpect(MockMvcResultMatchers.status().isCreated());
//        Mockito.verify(issuerService, Mockito.times(1)).save(ArgumentMatchers.any(IssuerDto.class));
//        Mockito.verifyNoMoreInteractions(issuerService);
//    }
//
//    @Test
//    public void update() throws Exception {
//        Mockito.when(issuerService.update(ArgumentMatchers.any(), ArgumentMatchers.anyLong())).thenReturn(IssuerBuilder.getDto());
//
//        mockMvc.perform(
//                        MockMvcRequestBuilders.put(ENDPOINT_URL + "/1")
//                                .contentType(MediaType.APPLICATION_JSON)
//                                .content(CustomUtils.asJsonString(IssuerBuilder.getDto())))
//                .andExpect(MockMvcResultMatchers.status().isOk());
//        Mockito.verify(issuerService, Mockito.times(1)).update(ArgumentMatchers.any(IssuerDto.class), ArgumentMatchers.anyLong());
//        Mockito.verifyNoMoreInteractions(issuerService);
//    }
//
//    @Test
//    public void delete() throws Exception {
//        Mockito.doNothing().when(issuerService).deleteById(ArgumentMatchers.anyLong());
//        mockMvc.perform(
//                MockMvcRequestBuilders.delete(ENDPOINT_URL + "/1")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(CustomUtils.asJsonString(IssuerBuilder.getIds()))).andExpect(MockMvcResultMatchers.status().isOk());
//        Mockito.verify(issuerService, Mockito.times(1)).deleteById(Mockito.anyLong());
//        Mockito.verifyNoMoreInteractions(issuerService);
//    }
//}