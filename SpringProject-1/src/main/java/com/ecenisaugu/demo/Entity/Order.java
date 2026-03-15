package com.ecenisaugu.demo.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Orders")
public class Order extends Base {

    @ManyToOne
    @JoinColumn(name = "customerId")
    private Customer customer;

    private double totalPrice;

    private int code;

    @OneToMany(mappedBy =  "order", cascade = {CascadeType.REFRESH, CascadeType.MERGE, CascadeType.PERSIST})

    private List<OrderItem> orderItems =  new ArrayList<>();
}
