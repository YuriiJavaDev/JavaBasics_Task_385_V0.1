package com.yurii.pavlenko.library.models;

/**
 * A record representing a book in the digital library.
 * Records are immutable data carriers that automatically provide
 * constructors and accessors.
 */
public record BookCard(String title, String author, String description) {
    // No additional code needed: Java generates title(), author(),
    // toString(), equals(), and hashCode() automatically.
}