package com.kata.api_cervezas.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cat_name") 
    private String catName;

    @Column(name = "last_mod")
    private LocalDateTime lastMod;
}
