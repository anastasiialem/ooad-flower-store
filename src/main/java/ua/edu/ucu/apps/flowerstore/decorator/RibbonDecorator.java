package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Adds 40 to the price and "with a ribbon" to the description. */
public class RibbonDecorator extends ItemDecorator {
    private static final double PRICE = 40;

    public RibbonDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return PRICE;
    }

    @Override
    protected String extraDescription() {
        return "with a ribbon";
    }
}
