package com.saaspadaria.backend_saaspadaria.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EmployeeFuction {

    MANAGER("General Manager"),
    BAKER("Master Baker"),
    ATTENDANT("Customer Service");

    private final String description;
}
