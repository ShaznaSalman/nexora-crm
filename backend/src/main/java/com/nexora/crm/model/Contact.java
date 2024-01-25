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

    private String lastName;

    @Email
    private String email;

    private String phone;

    private String accountId;
    /** Display name of the linked account, filled in by the service. */
    private String accountName;

    private String jobTitle;
}
