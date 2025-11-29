package org.com.financeapp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
public class Transaction extends BaseModel{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trans_id;
    private Long user_id;
    private Double Amount;
    private Long category_id;

    @CreationTimestamp
    private Date date;
    private String note;
}
