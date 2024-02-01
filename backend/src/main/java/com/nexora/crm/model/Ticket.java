package com.nexora.crm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Ticket extends BaseEntity {
    @NotBlank(message = "Subject is required")
    private String subject;

    private String accountId;
    /** Display name of the linked account, filled in by the service. */
    private String accountName;

    @Pattern(regexp = "LOW|MEDIUM|HIGH|URGENT")
    private String priority;

    @Pattern(regexp = "OPEN|IN_PROGRESS|RESOLVED|CLOSED")
    private String status;

    private String assignee;

    private String description;
}
