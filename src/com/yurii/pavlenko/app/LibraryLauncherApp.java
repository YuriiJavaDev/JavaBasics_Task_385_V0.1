package com.yurii.pavlenko.app;

import com.yurii.pavlenko.library.models.BookCard;

/**
 * Main application for the digital library system.
 */
public class LibraryLauncherApp {

    public static void main(String[] args) {
        // Create an instance of the book card record
        BookCard favorite = new BookCard(
        "Illusions - The Adventures of a Reluctant Messiah", "Richard Bach",
   "The story of an encounter with a messiah who teaches that the world is an illusion."
        );

        // Display book details using record accessors
        System.out.println("Title: " + favorite.title());
        System.out.println("Author: " + favorite.author());
        System.out.println("Description: " + favorite.description());
    }
}