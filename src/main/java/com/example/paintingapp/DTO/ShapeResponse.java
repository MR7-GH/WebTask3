package com.example.paintingapp.DTO;

import java.time.LocalDateTime;

public class ShapeResponse {
    private Long id;
    private Double x;
    private Double y;
    private String type;
    private String color;

    // Constructors
    public ShapeResponse() {}

    public ShapeResponse(Long id, Double x, Double y, String type,String color) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.type = type;
        this.color = color;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String  getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

