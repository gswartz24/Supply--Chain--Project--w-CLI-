package com.portfolio.scm.model;

public class QuotedItem {
    private final String componentName;
    private final String spec;
    private final int quantity;
    private final long unitPriceCents;
    private final boolean matchesSpec;

    public QuotedItem(String componentName, String spec, int quantity, long unitPriceCents, boolean matchesSpec) {
        this.componentName = componentName;
        this.spec = spec;
        this.quantity = quantity;
        this.unitPriceCents = unitPriceCents;
        this.matchesSpec = matchesSpec;
    }

    @Override
    public String toString() {
    return componentName() + " (" + spec() + ") x" + quantity()
            + " @ $" + String.format("%.2f", unitPriceCents() / 100.0)
            + (matchesSpec() ? "" : " [INVALID]");
}

    public String componentName() {
        return componentName;
    }

    public String spec() {
        return spec;
    }

    public int quantity() {
        return quantity;
    }

    public long unitPriceCents() {
        return unitPriceCents;
    }

    public boolean matchesSpec() {
        return matchesSpec;
    }

    public long totalCostCents() {
        return unitPriceCents * quantity;
    }
}