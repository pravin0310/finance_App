package org.com.financeapp.models;

import jakarta.persistence.*;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long category_id;
    private String category_name;
    private String category_description;

    @Enumerated(EnumType.STRING)
    private CategoryType type;
}
