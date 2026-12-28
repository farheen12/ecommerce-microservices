package com.ecommerce.microservices.inventory_service.controller;

import com.ecommerce.microservices.inventory_service.clients.OrderClient;
import com.ecommerce.microservices.inventory_service.dto.ProductDto;
import com.ecommerce.microservices.inventory_service.service.impl.ProductServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
@Controller
@Slf4j
@RequestMapping("/products")
public class ProductController {

    private final ProductServiceImpl productService;
    private final RestClient restClient;
    private final DiscoveryClient discoveryClient;
    private final OrderClient orderClient;
    @GetMapping("/fetchOrders")
    public String fetchFromOrdersService(HttpServletRequest httpServletRequest) {

        //log.info(httpServletRequest.getHeader("x-custom-header"));

        ServiceInstance orderService = discoveryClient.getInstances("order-service").getFirst();

//        return restClient.get()
//                .uri(orderService.getUri() + "/orders/core/helloOrders")
//                .retrieve()
//                .body(String.class);
        return orderClient.helloOrders();
    }


    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllInventory() {
        List<ProductDto> inventories = productService.getAllInventory();
        return ResponseEntity.ok(inventories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getInventoryById(@PathVariable Long id) {
        ProductDto inventory = productService.getProductById(id);
        return ResponseEntity.ok(inventory);
    }

}
