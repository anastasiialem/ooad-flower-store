package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bucket of packs. {@link #getPrice()} asks each pack for its price (Law of Demeter) instead of
 * reaching through the pack into its flower.
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("pack must not be null");
        }
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return Collections.unmodifiableList(packs);
    }

    @Override
    public double getPrice() {
        return packs.stream().mapToDouble(FlowerPack::getPrice).sum();
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
