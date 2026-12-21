package org.example;

import java.util.ArrayList;
import java.util.List;

/** Aggregation: a Restaurant has MenuItems (1 to *), created elsewhere and passed in. */
public class Restaurant {
    private final String name;
    private final List<MenuItem> menu = new ArrayList<>();

    public Restaurant(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addToMenu(MenuItem item) {
        menu.add(item);
    }

    public boolean serves(MenuItem item) {
        return menu.contains(item);
    }

    public List<MenuItem> getMenu() { return List.copyOf(menu); }
}
