package com.saaspadaria.backend_saaspadaria.model;

import com.saaspadaria.backend_saaspadaria.model.enums.EmployeeFuction;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @ManyToOne
    @JoinColumn(name = "bakery_id")
    private Bakery bakery;

    @Enumerated(EnumType.STRING)
    private EmployeeFuction fuction;
}
