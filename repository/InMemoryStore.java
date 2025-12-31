package com.portfolio.scm.repository;

import java.util.*;

public class InMemoryStore<T> {
    private final Map<String, T> map = new HashMap<>();

    public void put(String id, T value) {
        map.put(id, value);
    }

    public Optional<T> get(String id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<T> all() {
        return new ArrayList<>(map.values());
    }
}
