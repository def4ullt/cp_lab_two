package org.example.customer.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public String name;

    @Column(nullable = false, unique = true)
    public String email;

    @Column(name = "totalorders", nullable = false)
    public int totalOrders = 0;

    public CustomerEntity() {}

    public CustomerEntity(String name, String email) {
        this.name = name;
        this.email = email;
    }
}