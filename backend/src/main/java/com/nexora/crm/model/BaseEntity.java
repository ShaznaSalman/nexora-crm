package com.nexora.crm.model;

import lombok.Data;

@Data
public abstract class BaseEntity {
    private String id;
    private String createdAt;
    private String updatedAt;
}
