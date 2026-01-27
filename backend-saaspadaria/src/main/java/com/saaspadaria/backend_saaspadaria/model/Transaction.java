package com.saaspadaria.backend_saaspadaria.model;

import com.saaspadaria.backend_saaspadaria.model.enums.StatusTransaction;
import com.saaspadaria.backend_saaspadaria.model.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(name =  "product_quantity", nullable = false)
    private Integer productQuantity;

    @Column(nullable = false)
    private BigDecimal credits;

    @Column(name = "date")
    private LocalDateTime transactiondate;

    @Enumerated(EnumType.STRING)
    private StatusTransaction status;


    @PrePersist
    protected void onCreate() {
        transactiondate = LocalDateTime.now();
    }
}
