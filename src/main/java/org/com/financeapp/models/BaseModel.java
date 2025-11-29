package org.com.financeapp.models;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public class BaseModel {

    @Column(name = "create_date", updatable = false)
    public LocalDateTime CreateDate;

    @Column(name = "update_date")
    public LocalDateTime UpdateDate;
}
