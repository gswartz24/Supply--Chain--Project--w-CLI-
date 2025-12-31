package com.portfolio.scm.model;

import java.util.ArrayList;
import java.util.List;

public class Quote {
    private final String id;
    private final String orderId;
    private final String vendorId;
    private final int leadDays;
    private final List<QuotedItem> items;



    public Quote(String id, String orderId, String vendorId, int leadDays, List<QuotedItem> items) {
        this.id = id;
        this.orderId = orderId;
        this.vendorId = vendorId;
        this.leadDays = leadDays;
        this.items = new ArrayList<>(items);
    }

    public String getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getVendorId() { return vendorId; }
    public int getLeadDays() { return leadDays; }
    public List<QuotedItem> getItems() { return items; }

    public long totalCostCents() {
        return items.stream().mapToLong(QuotedItem::totalCostCents).sum();
    }

    public boolean meetsAllSpecs() {
        return items.stream().allMatch(QuotedItem::matchesSpec);
    }

@Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Quote {")
          .append("id='").append(id).append('\'')
          .append(", orderId='").append(orderId).append('\'')
          .append(", vendorId='").append(vendorId).append('\'')
          .append(", leadDays=").append(leadDays)
          .append(", meetsAllSpecs=").append(meetsAllSpecs())
          .append(", total=$").append(String.format("%.2f", totalCostCents() / 100.0))
          .append(", items=").append(items)
          .append("}");
        return sb.toString();
    }
}

