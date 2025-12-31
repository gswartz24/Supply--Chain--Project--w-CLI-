package com.portfolio.scm.service;

import com.portfolio.scm.model.*;
import com.portfolio.scm.repository.InMemoryStore;
import com.portfolio.scm.util.Ids;
import java.util.stream.Collectors;

import java.util.List;

public class VendorService {
    private final InMemoryStore<Vendor> vendors =  new InMemoryStore<>();
    private final   InMemoryStore<Quote> quotes = new InMemoryStore<>();

    public Vendor createVendor(String name, double rating) {
        Vendor v = new Vendor(Ids.newId("V"), name, rating);
        vendors.put(v.getId(), v);
        return v;
    }

    public List<Vendor> listVendors() {
        return vendors.all();
    }

    public Quote submitQuote(String orderId, String vendorId, int leadDays, List<QuotedItem> items) {
        Quote q = new Quote(Ids.newId("Q"), orderId, vendorId, leadDays, items);
        quotes.put(q.getId(), q);
        return q;
    }

    public List<Quote> getQuotesForOrder(String orderId) {
        return quotes.all().stream()
                .filter(q -> q.getOrderId().equals(orderId))
                .collect(Collectors.toList());
    }
}


