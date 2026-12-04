package ua.edu.ucu.apps.flowerstore.flower;

import java.util.Objects;

/** A single flower: sepal length, colour, price and type. */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        this.flowerType = Objects.requireNonNull(flowerType, "flowerType");
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        Objects.requireNonNull(other, "other");
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("sepal length must not be negative: " + sepalLength);
        }
        this.sepalLength = sepalLength;
    }

    /** The hex code of the colour, or {@code null} if no colour was set. */
    public String getColor() {
        return color == null ? null : color.toString();
    }

    public boolean hasColor(FlowerColor expected) {
        return color == expected;
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price must not be negative: " + price);
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
