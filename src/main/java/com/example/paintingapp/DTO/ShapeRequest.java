package com.example.paintingapp.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ShapeRequest {
    @NotNull(message = "X coordinate is required")
    private Double x;

    @NotNull(message = "Y coordinate is required")
    private Double y;

    @NotBlank(message = "Type is required")
    private String type;

    // Constructors
    public ShapeRequest() {}

    public ShapeRequest(Double x, Double y, String type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    // Getters and Setters
    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public Double getY() {
        return y;
    }

    public void setY(Double y) {
        this.y = y;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}