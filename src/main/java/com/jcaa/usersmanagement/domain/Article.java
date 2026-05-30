package com.jcaa.usersmanagement.domain;

public class Article {

    private String id;
    private String name;
    private double widthMeters;
    private double heightMeters;
    private double price;
    private boolean isInsured;

    public Article(String id, String name, double widthMeters,
                   double heightMeters, double price, boolean isInsured) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID es obligatorio.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (widthMeters <= 0) {
            throw new IllegalArgumentException("El ancho debe ser mayor que cero.");
        }

        if (heightMeters <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero.");
        }

        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }

        this.id = id;
        this.name = name;
        this.widthMeters = widthMeters;
        this.heightMeters = heightMeters;
        this.price = price;
        this.isInsured = isInsured;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID es obligatorio.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.name = name;
    }

    public double getWidthMeters() {
        return widthMeters;
    }

    public void setWidthMeters(double widthMeters) {
        if (widthMeters <= 0) {
            throw new IllegalArgumentException("El ancho debe ser mayor que cero.");
        }
        this.widthMeters = widthMeters;
    }

    public double getHeightMeters() {
        return heightMeters;
    }

    public void setHeightMeters(double heightMeters) {
        if (heightMeters <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero.");
        }
        this.heightMeters = heightMeters;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.price = price;
    }

    public boolean isInsured() {
        return isInsured;
    }

    public void setInsured(boolean insured) {
        isInsured = insured;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", widthMeters=" + widthMeters +
                ", heightMeters=" + heightMeters +
                ", price=" + price +
                ", isInsured=" + isInsured +
                '}';
    }
}