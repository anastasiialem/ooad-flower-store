package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;

/** What a customer is looking for. A null field means "any". */
public record FlowerSpec(FlowerType type, FlowerColor color, Double maxPrice) {

    public boolean matches(Flower flower) {
        if (flower == null) {
            return false;
        }
        return (type == null || type == flower.getFlowerType())
                && (color == null || flower.hasColor(color))
                && (maxPrice == null || flower.getPrice() <= maxPrice);
    }
}
