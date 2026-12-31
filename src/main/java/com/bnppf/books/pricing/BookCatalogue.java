package com.bnppf.books.pricing;

import java.util.Set;

public class BookCatalogue {

    private final Set<String> availableTitles;

    public BookCatalogue(Set<String> availableTitles) {
        this.availableTitles = Set.copyOf(availableTitles);
    }

    public void validateTitle(String title) {
        if (title == null || !availableTitles.contains(title)) {
            throw new IllegalArgumentException("Unknown book title: " + title);
        }
    }
}