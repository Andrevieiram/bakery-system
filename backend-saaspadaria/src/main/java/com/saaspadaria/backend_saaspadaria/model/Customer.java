package com.saaspadaria.backend_saaspadaria.model;

import com.saaspadaria.backend_saaspadaria.model.enums.StatusClient;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer extends User {

    @Column(name = "credit_balance", nullable = false)
    private BigDecimal creditBalance;

    @Enumerated(EnumType.STRING)
    private StatusClient status;

    @ManyToOne
    @JoinColumn(name = "bakery_id")
    private Bakery bakery;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;
}
