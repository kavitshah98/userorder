package com.userorder.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.userorder.dto.OrderRequestDTO;
import com.userorder.dto.OrderResponseDTO;
import com.userorder.service.OrderService;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false)
public class OrderControllerTest {
    
    @Autowired 
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /orders - create order successfully")
    public void shouldCreateOrderSuccessfully() throws Exception {
        OrderResponseDTO orderResponseDTO = new OrderResponseDTO(1L, "iceCream", 10.0, "Shipped");

        when(orderService.addOrder(any(OrderRequestDTO.class))).thenReturn(orderResponseDTO);

        OrderRequestDTO request = new OrderRequestDTO("iceCream",10.0, 1L, 0);

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.product").value("iceCream"))
                .andExpect(jsonPath("$.amount").value(10.0));
                
    }

    @Test
    public void shouldgetAllOrdersSuccessfully() throws Exception {
        List<OrderResponseDTO> orders = List.of(new OrderResponseDTO(1L, "test1", 10.0, "Shipped"),
        new OrderResponseDTO(2L, "test2", 20.0, "Delivered"));

        when(orderService.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/orders"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$", hasSize(2))) 
            .andExpect(jsonPath("$[0].id", is(1)))
            .andExpect(jsonPath("$[0].product", is("test1")))
            .andExpect(jsonPath("$[0].amount", is(10.0)))
            .andExpect(jsonPath("$[0].status", is("Shipped")))
            .andExpect(jsonPath("$[1].id", is(2)))
            .andExpect(jsonPath("$[1].product", is("test2")))
            .andExpect(jsonPath("$[1].amount", is(20.0)))
            .andExpect(jsonPath("$[1].status", is("Delivered")));
    }

    @Test
    public void shouldGetOrderByIdSuccessfully() throws Exception {
        OrderResponseDTO orderResponseDTO = new OrderResponseDTO(1L, "test", 10.0, "Shipped");

        when(orderService.getOrderById(anyLong())).thenReturn(orderResponseDTO);

        mockMvc.perform(get("/orders/1"))
            .andExpect(jsonPath("$.id", is(1)))
            .andExpect(jsonPath("$.product").value("test"))
            .andExpect(jsonPath("$.amount").value(10.0))
            .andExpect(jsonPath("$.status").value("Shipped"));
    }
    @Test
    public void shouldGetPagedOrdersSuccessfully() throws Exception {
        List<OrderResponseDTO> orders = List.of(
            new OrderResponseDTO(1L, "test1", 10.0, "Shipped"),
            new OrderResponseDTO(2L, "test2", 20.0, "Delivered")
        );

        Page<OrderResponseDTO> orderPages = new PageImpl<>(orders, PageRequest.of(0, 2), orders.size());
        
        when(orderService.getAllOrdersPaged(0, 2, "id")).thenReturn(orderPages);

        mockMvc.perform(get("/orders/paged").param("page", "0").param("size", "2"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.size").value(2))
            .andExpect(jsonPath("$.number").value(0))
            .andExpect(jsonPath("$.content[0].id").value(1))
            .andExpect(jsonPath("$.content[1].id").value(2)); 
    }
}
