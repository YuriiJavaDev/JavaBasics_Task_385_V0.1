# Digital Library: Data Records (JavaBasics_Task_385_V0.1)

## 📖 Description
Modern Java development focuses on reducing boilerplate code for classes that primarily act as data carriers. This project demonstrates the use of **Java Records**. By defining `BookCard` as a record, we eliminate the need for manual constructor definition and getter methods. This ensures that our "digital library cards" are immutable, thread-safe, and highly readable, following the best practices of functional and clean code architecture.

## 📋 Requirements Compliance
- **Concise Modeling**: Utilized the `record` keyword to define the `BookCard` structure in a single line.
- **Immutability**: Guaranteed that book details cannot be changed after creation, a core feature of records.
- **Modern Syntax**: Used accessor methods like `favorite.title()` instead of the traditional `get` prefix.
- **Template Adherence**: Followed the specific project structure and package naming requested.

## 🚀 Architectural Stack
- Java 16+ (Records)

## 🏗️ Implementation Details
- **BookCard**: A record representing an immutable book entry.
- **LibraryLauncherApp**: The entry point for creating and displaying book information.

## 📋 Expected result
```text
Title: Illusions - The Adventures of a Reluctant Messiah
Author: Richard Bach
Description: The story of an encounter with a messiah who teaches that the world is an illusion.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_385/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── LibraryLauncherApp.java
    │                 └── library/
    │                     └── models/
    │                         └── BookCard.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.library.models.BookCard;

public class LibraryLauncherApp {

    public static void main(String[] args) {

        BookCard favorite = new BookCard(
                "Illusions: The Adventures of a Reluctant Messiah", "Richard Bach",
                "The story of an encounter with a messiah who teaches that the world is an illusion."
        );

        System.out.println("Title: " + favorite.title());
        System.out.println("Author: " + favorite.author());
        System.out.println("Description: " + favorite.description());
    }
}
```
```java
package com.yurii.pavlenko.library.models;

public record BookCard(String title, String author, String description) {
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
