package com.saaspadaria.backend_saaspadaria.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bakery {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private Long cnpj;

    @OneToMany(mappedBy = "bakery")
    private List<Customer> customersBakery = new ArrayList<>();

    @OneToMany(mappedBy = "bakery")
    private List<Employee> employeesBakery = new ArrayList<>();

    @OneToMany(mappedBy = "bakery", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> products;
}