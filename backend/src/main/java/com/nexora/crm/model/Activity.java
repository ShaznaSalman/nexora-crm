package com.nexora.crm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Activity extends BaseEntity {
    @NotBlank(message = "Subject is required")
    private String subject;

