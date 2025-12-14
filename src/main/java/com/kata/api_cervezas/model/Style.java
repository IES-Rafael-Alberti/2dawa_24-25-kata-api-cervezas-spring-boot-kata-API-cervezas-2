package com.kata.api_cervezas.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "styles")
public class Style {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "style_name") 
    private String styleName;

    @ManyToOne
    @JoinColumn(name = "cat_id")
    private Category category;

    @Column(name = "last_mod")
    private LocalDateTime lastMod;
}
