package com.nexora.crm.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Contact extends BaseEntity {
    @NotBlank(message = "First Name is required")
    private String firstName;

