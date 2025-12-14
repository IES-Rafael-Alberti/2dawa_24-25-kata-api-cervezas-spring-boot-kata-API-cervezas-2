package com.kata.api_cervezas.dto;

import java.time.LocalDateTime;

public class BeerDTO {
    private Long id;
    private String name;
    private String descript;
    private Float abv;
    private Float ibu;
    private String categoryName;
    private String breweryName;

    // Constructores
    public BeerDTO() {}

    public BeerDTO(Long id, String name, String descript, Float abv, Float ibu, String categoryName, String breweryName) {
        this.id = id;
        this.name = name;
        this.descript = descript;
        this.abv = abv;
        this.ibu = ibu;
        this.categoryName = categoryName;
        this.breweryName = breweryName;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescript() { return descript; }
    public void setDescript(String descript) { this.descript = descript; }
    public Float getAbv() { return abv; }
    public void setAbv(Float abv) { this.abv = abv; }
    public Float getIbu() { return ibu; }
    public void setIbu(Float ibu) { this.ibu = ibu; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getBreweryName() { return breweryName; }
    public void setBreweryName(String breweryName) { this.breweryName = breweryName; }
}
