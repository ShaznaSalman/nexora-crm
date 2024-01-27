package com.nexora.crm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Deal extends BaseEntity {
    @NotBlank(message = "Deal is required")
    private String title;

    private String accountId;
    /** Display name of the linked account, filled in by the service. */
    private String accountName;

    @PositiveOrZero
    private Double amount;

    @Pattern(regexp = "PROSPECTING|PROPOSAL|NEGOTIATION|WON|LOST")
    private String stage;

    private Integer probability;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "must be yyyy-MM-dd")
    private String closeDate;
}
