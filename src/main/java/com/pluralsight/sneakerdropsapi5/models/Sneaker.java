package com.pluralsight.sneakerdropsapi5.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
public class Sneaker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 2, message = "needs to have 2 letter")
    private String model;

    @DecimalMin("1.0")
    private Double price;

    @Min(1940)
    private int releaseYear;

    @ManyToOne(optional = false)
    @NotNull
    private Brand brand;

    public Sneaker() {
    }

    public Sneaker(String model, Double price, int releaseYear, Brand brand) {
        this.model = model;
        this.price = price;
        this.releaseYear = releaseYear;
        this.brand = brand;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getReleaseYear() {
        return this.releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
}
