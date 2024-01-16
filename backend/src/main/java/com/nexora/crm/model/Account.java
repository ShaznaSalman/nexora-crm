package com.nexora.crm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Account extends BaseEntity {
    @NotBlank(message = "Company is required")
    private String name;

    @Pattern(regexp = "TECHNOLOGY|RETAIL|FINANCE|HEALTHCARE|MANUFACTURING|OTHER")
    private String industry;

    private String website;

    private String phone;

    @PositiveOrZero
    private Double annualRevenue;

    private String owner;
}
