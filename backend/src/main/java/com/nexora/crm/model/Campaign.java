package com.nexora.crm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Campaign extends BaseEntity {
    @NotBlank(message = "Name is required")
    private String name;

    @Pattern(regexp = "EMAIL|SOCIAL|SEARCH|EVENT")
    private String channel;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "must be yyyy-MM-dd")
    private String startDate;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "must be yyyy-MM-dd")
    private String endDate;

    @PositiveOrZero
    private Double budget;

    @PositiveOrZero
    private Integer leadsGenerated;
}
