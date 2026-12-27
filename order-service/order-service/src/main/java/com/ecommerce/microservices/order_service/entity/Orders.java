package com.ecommerce.microservices.order_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
public class Orders {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY
    )
    private Long id;

   @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
    private Double totalPrice;
    @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true,mappedBy="order")
    private List<OrderItem> items;
}
