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

    @Pattern(regexp = "CALL|EMAIL|MEETING|TASK")
    private String type;

    private String accountId;
    /** Display name of the linked account, filled in by the service. */
    private String accountName;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "must be yyyy-MM-dd")
    private String dueDate;

    private Boolean completed;

    private String notes;
}
