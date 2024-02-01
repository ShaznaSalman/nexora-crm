package com.nexora.crm.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Lead extends BaseEntity {
    @NotBlank(message = "Name is required")
    private String name;

    private String company;

    @Email
    private String email;

    @Pattern(regexp = "WEBSITE|REFERRAL|EVENT|COLD_CALL|SOCIAL")
    private String source;

    @Pattern(regexp = "NEW|CONTACTED|QUALIFIED|CONVERTED|LOST")
    private String status;

    @PositiveOrZero
    private Double estimatedValue;
}
