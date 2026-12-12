package com.example.vehiclerental.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank (message = "make is required")
    private String make;

    @NotBlank (message = "model is required")
    private String model;

    @NotBlank(message = "Category is Required")
    private String category;

    @NotNull (message = "Model Year is required")
    @Min(value = 1950, message = "Year must be more than 1950")
    @Max(value = 2050, message = "Year must be less than 2050")
    private Integer modelYear;

    @NotNull (message = "Daily Rate is required")
    @Positive(message = "Daily rate must be greater than zero")
    private Double dailyRate;

    @NotNull (message = "Availability status is Required")
    private Boolean available;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getModelYear() {
        return modelYear;
    }

    public void setModelYear(Integer modelYear) {
        this.modelYear = modelYear;
    }

    public Double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}