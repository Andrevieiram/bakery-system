package com.saaspadaria.backend_saaspadaria.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(name = "mensal_value", nullable = false)
    private BigDecimal mensalValue;

    @OneToMany(mappedBy = "Plan")
    private List<Customer> customersPlan = new ArrayList<>();



}
